/**
 *
 * Author: Asif Khan Email:<asif.cse12@gmail.com>
   Created Date:Sep 9, 2025
 */
package com.asifkhan.fileUpload.storage;


public class StorageException extends RuntimeException {

    public StorageException(String message) {
		super(message);
	}

    public StorageException(String message, Throwable cause) {
            super(message, cause);
    }
}
