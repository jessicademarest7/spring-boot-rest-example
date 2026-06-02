package com.khoubyari.example.api.rest;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

import com.khoubyari.example.domain.Room;
import com.khoubyari.example.exception.DataFormatException;
import com.khoubyari.example.service.RoomService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/*
 * Demonstrates how to set up RESTful API endpoints using Spring MVC
 */

@RestController
@RequestMapping(value = "/example/v1/rooms")
@Api(tags = {"rooms"})
public class RoomController extends AbstractRestHandler {

    @Autowired
    private RoomService roomService;

    @RequestMapping(value = "",
            method = RequestMethod.POST,
            consumes = {"application/json", "application/xml"},
            produces = {"application/json", "application/xml"})
    @ResponseStatus(HttpStatus.CREATED)
    @ApiOperation(value = "Create a room resource.", notes = "Returns the URL of the new resource in the Location header.")
    public void createRoom(@RequestBody Room room,
                                 HttpServletRequest request, HttpServletResponse response) {
        Room createdRoom = this.roomService.createRoom(room);
        response.setHeader("Location", request.getRequestURL().append("/").append(createdRoom.getId()).toString());
    }

    @RequestMapping(value = "",
            method = RequestMethod.GET,
            produces = {"application/json", "application/xml"})
    @ResponseStatus(HttpStatus.OK)
    @ApiOperation(value = "Get a paginated list of all rooms.", notes = "The list is paginated. You can provide a page number (default 0) and a page size (default 100)")
    public
    @ResponseBody
    Page<Room> getAllRooms(@ApiParam(value = "The page number (zero-based)", required = true)
                                      @RequestParam(value = "page", required = true, defaultValue = DEFAULT_PAGE_NUM) Integer page,
                                      @ApiParam(value = "Tha page size", required = true)
                                      @RequestParam(value = "size", required = true, defaultValue = DEFAULT_PAGE_SIZE) Integer size,
                                      HttpServletRequest request, HttpServletResponse response) {
        return this.roomService.getAllRooms(page, size);
    }

    @RequestMapping(value = "/{id}",
            method = RequestMethod.GET,
            produces = {"application/json", "application/xml"})
    @ResponseStatus(HttpStatus.OK)
    @ApiOperation(value = "Get a single room.", notes = "You have to provide a valid room ID.")
    public
    @ResponseBody
    Room getRoom(@ApiParam(value = "The ID of the room.", required = true)
                             @PathVariable("id") Long id,
                             HttpServletRequest request, HttpServletResponse response) throws Exception {
        Room room = this.roomService.getRoom(id);
        checkResourceFound(room);
        return room;
    }

    @RequestMapping(value = "/{id}",
            method = RequestMethod.PUT,
            consumes = {"application/json", "application/xml"},
            produces = {"application/json", "application/xml"})
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @ApiOperation(value = "Update a room resource.", notes = "You have to provide a valid room ID in the URL and in the payload. The ID attribute can not be updated.")
    public void updateRoom(@ApiParam(value = "The ID of the existing room resource.", required = true)
                                 @PathVariable("id") Long id, @RequestBody Room room,
                                 HttpServletRequest request, HttpServletResponse response) {
        checkResourceFound(this.roomService.getRoom(id));
        if (id != room.getId()) throw new DataFormatException("ID doesn't match!");
        this.roomService.updateRoom(room);
    }

    //todo: @ApiImplicitParams, @ApiResponses
    @RequestMapping(value = "/{id}",
            method = RequestMethod.DELETE,
            produces = {"application/json", "application/xml"})
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @ApiOperation(value = "Delete a room resource.", notes = "You have to provide a valid room ID in the URL. Once deleted the resource can not be recovered.")
    public void deleteRoom(@ApiParam(value = "The ID of the existing room resource.", required = true)
                                 @PathVariable("id") Long id, HttpServletRequest request,
                                 HttpServletResponse response) {
        checkResourceFound(this.roomService.getRoom(id));
        this.roomService.deleteRoom(id);
    }
}
