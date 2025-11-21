package com.ankush.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ankush.VO.ActorVO;
import com.ankush.service.IActorMgmtService;

import jakarta.servlet.http.HttpSession;

@Controller
public class ActorController 
{
	@Autowired
	private IActorMgmtService service;
	
   @GetMapping("/")
   public String showHome()
   {
	   //return LVN
	   return "welcome";
   }
   
   @GetMapping("/report") //Get(G)
   public String showReport(Map<String, Object> map)
   {
	   //use service
	   List<ActorVO> listVO = service.showAllActorDetails();
	   //put the data in model attribute
	   map.put("listVO", listVO);
	   //return LVN
	   return "show_report";
   }
   
   @GetMapping("/add")//for launching add actor form page
   public String addActor(@ModelAttribute("actor") ActorVO vo)
   {
	   //return LVN
	   return "register_actor_form";
   }
   
   
 /*  // double posting problem
   @PostMapping("/add")
   public String saveActor(@ModelAttribute("actor") ActorVO vo, Map<String,Object> map)
   {
	   //use Service
	   String msg = service.saveActor(vo);
	   List<ActorVO> listVO = service.showAllActorDetails();
	   //keep result in model attribute
	   map.put("resultMsg", msg);
	   map.put("listVO", listVO);
	   //return LVN
	   return "show_report";
   } */
   
 /*  //double posting problem solution
   @PostMapping("/add") //POSt(p)
   public String saveActor(@ModelAttribute("actor") ActorVO vo, Map<String,Object> map)
   {
	   //use Service
	   String msg = service.saveActor(vo);
	   //keep result in model attribute
	   map.put("resultMsg", msg);
	   //return LVN
	   return "redirect:report"; //Redirect (R)
   }*/
    
 //Msg problem solution (This solution is Recomunded)
   @PostMapping("/add") //POSt(p)
   public String saveActor(@ModelAttribute("actor") ActorVO vo, 
		                    RedirectAttributes atribute,Map<String, Object> map)
   {
	   try
	   {
	   //use Service
	   String msg = service.saveActor(vo);
	   //keep result in model attribute
	   atribute.addFlashAttribute("resultMsg", msg);
	   //return LVN
	   return "redirect:report"; //Redirect (R)
	   }
	   catch(Exception e)
	   {
		   map.put("errorMsg",e.getMessage());
		   return "show_error";
	   }
   }
   
/*  //if we print msg after refreshing browser (Optional)
   @PostMapping("/add") //POSt(p)
   public String saveActor(@ModelAttribute("actor") ActorVO vo, 
		                    HttpSession ses)
   {
	   try {
	   //use Service
	   String msg = service.saveActor(vo);
	   //keep result in model attribute
	   ses.setAttribute("resultMsg", msg);
	   //return LVN
	   return "redirect:report"; //Redirect (R)
	   }
	   catch(Exception e)
	   {
		   return "show_error";
	   }
   }*/
   
   @GetMapping("/edit") // launching form edit actor form page
   public String editActorFormPage(@RequestParam("no") Integer no,
		                              @ModelAttribute("actor") ActorVO actorVO)
   {
	   //use service
	   ActorVO actorVO1 = service.showActorById(no);
	   BeanUtils.copyProperties(actorVO1, actorVO);
	    //return LVN
	   return "edit_actor_form";
   }
   
   @PostMapping("/edit") 
   public String editActor(@ModelAttribute("actor") ActorVO actorVO,
		                              RedirectAttributes attrs)
   {
	   //use service
	  String msg = service.editActor(actorVO);
	  //keep the result in model attribute
	  attrs.addAttribute("resultMsg", msg);
	    //return LVN
	   return "redirect:report";
   }
   
   @GetMapping("/delete")
   public String deleteActor(@RequestParam("no") int id,
		                       RedirectAttributes attrs)
   {
	   //use service
	   String msg = service.deleteById(id);
	   //keep the result in model attribute
	   attrs.addFlashAttribute("resultMsg",msg);
	   //redirect the request
	   return "redirect:report";
   }
   
}
