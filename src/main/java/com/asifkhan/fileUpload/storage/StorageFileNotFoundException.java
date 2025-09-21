/**
 *
 * Author: Asif Khan Email:<asif.cse12@gmail.com>
   Created Date:Sep 9, 2025
 */
package com.asifkhan.fileUpload.storage;


public class StorageFileNotFoundException  extends StorageException {

    public StorageFileNotFoundException(String message) {
            super(message);
    }

    public StorageFileNotFoundException(String message, Throwable cause) {
            super(message, cause);
    }
}
