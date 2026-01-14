package com.downloadpdffile;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class PDFFileDownloadPlaceInLocation {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		String downloadDir = System.getProperty("user.dir") + File.separator + "jenkinsDownloaded";
		File downloadFolder = new File(downloadDir);

		if (!downloadFolder.exists()) {
			downloadFolder.mkdir();
			System.out.println("Download folder created.");
		}

		Map<String, Object> prefs = new HashMap<>();
		prefs.put("download.default_directory", downloadDir);
		prefs.put("download.prompt_for_download", false);

		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("prefs", prefs);

		WebDriver driver = new ChromeDriver(options);

		driver.get("https://get.jenkins.io/war-stable/2.516.2/jenkins.war");

		// Expected downloaded file
		File downloadedFile = new File(downloadFolder, "jenkins.war");

		// Chrome temporary download file
		File tempDownload = new File(downloadFolder, "jenkins.war.crdownload");

		System.out.println("Downloading file...");
		while (!downloadedFile.exists() || tempDownload.exists()) {
			System.out.println("Waiting for File to downloading......");
			Thread.sleep(1000);
		}

		System.out.println("File Downloaded Successfully");

		driver.quit();
	}

}