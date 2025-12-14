package org.example.exception;

public class RepositoryException extends BaseException{

        public RepositoryException(String message, Throwable cause) {
            super(message);
            initCause(cause);
        }
}
