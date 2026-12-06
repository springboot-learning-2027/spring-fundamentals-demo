package spring.web.example.controllers.mvc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpSession;
import spring.web.example.dtos.PersonDTO;
import spring.web.example.services.ReadWriteService;

@Controller
@RequestMapping("/mvc")
public class MvcResponseController {

    private final ReadWriteService service;

    /* GET: render the page */
    @RequestMapping(path = "", method = RequestMethod.GET)
    public ModelAndView getAllPersons(ModelAndView modelAndView, HttpSession session) {
        setViewAttributes(modelAndView, session);
        modelAndView.setStatus(HttpStatus.OK);
        return modelAndView;
    }

    /* POST: add, then redirect to GET /mvc */
    @RequestMapping(path = "", method = RequestMethod.POST)
    public String addNewPerson(@ModelAttribute PersonDTO personDTO, HttpSession session) {
        service.addNewPerson(personDTO);
        session.setAttribute("message", "Person added successfully.");
        return "redirect:/mvc";
    }

    /* PUT: full update, id in path, then redirect */
    @RequestMapping(path = "/{id}", method = RequestMethod.PUT)
    public String updatePerson(
            @PathVariable("id") Integer id,
            @ModelAttribute PersonDTO personDTO,
            HttpSession session) {
        service.updatePerson(personDTO, id);
        session.setAttribute("message", "Person with id='" + id + "'' updated.");
        return "redirect:/mvc";
    }

    /* PATCH: partial update, id in path, then redirect */
    @RequestMapping(path = "/{id}", method = RequestMethod.PATCH)
    public String partialUpdatePerson(
            @PathVariable("id") Integer id,
            @ModelAttribute PersonDTO personDTO,
            HttpSession session) {
        service.partialUpdatePerson(personDTO, id);
        session.setAttribute("message", "Person with id='" + id + "'' patched.");
        return "redirect:/mvc";
    }

    /* DELETE: id as request parameter, then redirect */
    @RequestMapping(path = "", method = RequestMethod.DELETE)
    public String deletePerson(@RequestParam("id") Integer id, HttpSession session) {
        service.deletePerson(id);
        session.setAttribute("message", "Person id='" + id + "'' removed.");
        return "redirect:/mvc";
    }

    private void setViewAttributes(ModelAndView modelAndView, HttpSession session) {
        modelAndView.setViewName("index");
        modelAndView.addObject("personCount", service.personCount());
        modelAndView.addObject("nextPersonId", service.nextPersonId());
        session.setAttribute("persons", service.getAllPersons());

        /* One-time message: move it from the session to the model so the page alerts only once. */
        Object message = session.getAttribute("message");
        if (message != null) {
            modelAndView.addObject("message", message.toString());
            session.removeAttribute("message");
        }
    }

    @Autowired
    public MvcResponseController(ReadWriteService service) {
        this.service = service;
    }

}
