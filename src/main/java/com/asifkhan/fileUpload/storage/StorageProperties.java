/**
 *
 * Author: Asif Khan Email:<asif.cse12@gmail.com>
   Created Date:Sep 9, 2025
 */
package com.asifkhan.fileUpload.storage;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("storage")
public class StorageProperties {
    
    private String location = "D:\\asif\\fileUpload\\src\\main\\resources\\upload-dir";

//    public String getLocation() {
//        return location;
//    }
//
//    public void setLocation(String location) {
//        this.location = location;
//    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
    

}
