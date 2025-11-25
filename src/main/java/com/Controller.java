package com;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
	@GetMapping(value="/get")
	public String gethello()
	{
		return "Hello Worlds";		//http://localhost:8080/get
	}
	
	@GetMapping(value="/get1/{a}")
	public String gethello1(@PathVariable String a)
	{
		return "Hello"+a;			//http://localhost:8080/get1/Aarthi
	}
	
	@GetMapping(value="/get2/{a}/{b}")
	public String gethello2(@PathVariable String a,@PathVariable String b)
	{
		return "Hello"+a+" "+b;		//http://localhost:8080/get2?a=varun&b=karthi
	}
	
	@GetMapping(value="/get3")
	public String gethello3(@RequestParam String a,@RequestParam String b)
	{
		if(a.equals("Onesoft") && b.equals("Onesoft@994030"))
		{
			return "Login Success";
		}
		else {
			return "Login Failed";			//http://localhost:8080/get3?a=Onesoft&b=Onesoft@994030
		}
	}
	
	@GetMapping(value="/get4/{a}/{b}")
	public String gethello4(@PathVariable String a,@PathVariable String b)
	{
		if(a.equals("Onesoft") && b.equals("Onesoft@994030"))
		{
			return "Login Success";			//http://localhost:8080/get4Onesoft/Onesoft@994030
		}
		else {
			return "Login Failed";
		}
	}
	@GetMapping(value="/get5")
	public Employee gethello5(@RequestBody Employee a)
	{
		return a;
	}
	@GetMapping(value="/get6")
	public List<Employee> gethello6(@RequestBody List<Employee> a)
	{
		return a;
	}
	@GetMapping(value="/get7/{a}/{b}/{c}")
	public int gethello7(@PathVariable int a, @PathVariable int b,@PathVariable int c)
	{
		if(a>b && a>c)
		{
			return a;
		}
		else if(b>a && b>c)
		{
			return b;
		}
		else {
			return c;
		}
	}
	@GetMapping(value="/get8")
	public int gethello8(@RequestParam int a,@RequestParam int b)
	{
		if(a>b)
		{
			return a;
		}
		else {
			return b;
		}
	}
	@GetMapping(value="/getprime/{a}/{b}")
	public List<Integer> getPrime(@PathVariable Integer a,@PathVariable Integer b)
	{
		ArrayList<Integer> num=new ArrayList<>();
		for(int i=a;i<b;i++)
		{
			boolean isPrime=true;
			for(int j=2;j<i;j++)
			{
				if(i%j==0)
				{
					isPrime=false;
					break;
				}
			}
			if(isPrime==true)
			{
				num.add(i);
			}
		}
		return num;
	}
	@GetMapping("/prime/{a}/{b}")
	public List<Integer> Prime(@PathVariable Integer a,@PathVariable Integer b)
	{
//		ArrayList<Integer> num=new ArrayList<>();
		List<Integer> prime=IntStream.range(a, b).boxed().filter(x->IntStream.range(2,(int) Math.sqrt(x)+1).boxed().noneMatch(y->x%y==0)).collect(Collectors.toList());
		return prime;
	}
}
