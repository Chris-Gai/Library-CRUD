package com.evait.library.config;

import com.evait.library.dao.impl.AuthorDAOImpl;
import com.evait.library.dao.impl.BookDAOImpl;
import com.evait.library.dao.impl.LoanDAOImpl;
import com.evait.library.service.AuthorService;
import com.evait.library.service.BookService;
import com.evait.library.service.LoanService;
import com.evait.library.ui.AuthorMenu;
import com.evait.library.ui.BookMenu;
import com.evait.library.ui.LoanMenu;
import com.evait.library.util.BackgroundTaskService;

import java.util.Scanner;

public class AppContext {

    private final BackgroundTaskService backgroundTaskService;
    private final AuthorMenu authorMenu;
    private final BookMenu   bookMenu;
    private final LoanMenu   loanMenu;

    public AppContext(Scanner scanner) {
        AuthorDAOImpl authorDAO = new AuthorDAOImpl();
        BookDAOImpl   bookDAO   = new BookDAOImpl();
        LoanDAOImpl   loanDAO   = new LoanDAOImpl();

        TransactionManager txManager = new TransactionManager();

        AuthorService authorService = new AuthorService(authorDAO);
        BookService   bookService   = new BookService(bookDAO, authorService);
        LoanService   loanService   = new LoanService(loanDAO, bookDAO, bookService, txManager);

        this.backgroundTaskService = new BackgroundTaskService();
        backgroundTaskService.scheduleBookBackup(bookService::listAll, 5);

        this.authorMenu = new AuthorMenu(authorService, scanner);
        this.bookMenu   = new BookMenu(bookService, backgroundTaskService, scanner);
        this.loanMenu   = new LoanMenu(loanService, backgroundTaskService, scanner);
    }

    public AuthorMenu            getAuthorMenu()           { return authorMenu; }
    public BookMenu              getBookMenu()             { return bookMenu; }
    public LoanMenu              getLoanMenu()             { return loanMenu; }
    public BackgroundTaskService getBackgroundTaskService(){ return backgroundTaskService; }
}
