/**
 *
 * Author: Asif Khan Email:<asif.cse12@gmail.com>
   Created Date:Sep 9, 2025
 */
package com.asifkhan.fileUpload.storage;

import java.util.stream.Stream;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.Path;


public interface StorageService {
    
    void init();
    void store(MultipartFile file);
    
    Stream<Path> loadAll();
    Path load(String filename);
    
    Resource loadAsResource(String filename);
    
    void deleteAll();

}
