package com.ashar.ibnu.belajar.aplikasi.crud;

import java.text.SimpleDateFormat;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class FormMahasiswaServlet extends HttpServlet {
	private MahasiswaDao mahasiswaDao = new MahasiswaDao();

	public void doGet(HttpServletRequest req, HttpServletResponse res){

	}

	
	public void doPost(HttpServletRequest req, HttpServletResponse res){
		try {
		Mahasiswa m = new Mahasiswa();
		m.setNpm(req.getParameter("npm"));
		m.setNama(req.getParameter("nama"));
		m.setTempatLahir(req.getParameter("tempatLahir"));
		
		String strTanggalLahir = req.getParameter("tanggalLahir");
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		m.setTanggalLahir(formatter.parse(strTanggalLahir));
		
		m.setJenisKelamin(JenisKelamin.valueOf(req.getParameter("jenisKelamin").toUpperCase()));
		m.setAlamat(req.getParameter("alamat"));

		mahasiswaDao.simpan(m);

		res.sendRedirect("form.html");
		} catch (Exception err){
 		  err.printStackTrace();
		}

	}

}