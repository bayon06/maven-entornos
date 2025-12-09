package com.entornos.prueba_maven;

import com.google.gson.Gson;

public class PruebaGson {

	public static void main(String[] args) {
		Gson gson=new Gson();
		String json=gson.toJson("Hola mundo");
		System.out.println(json);
	}

}
