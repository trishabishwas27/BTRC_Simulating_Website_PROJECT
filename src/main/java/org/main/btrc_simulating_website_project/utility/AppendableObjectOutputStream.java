package org.main.btrc_simulating_website_project.utility;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.OutputStream;

// Sir's class: writes NO header, so new objects can be appended to a file that already has a header.
public class AppendableObjectOutputStream extends ObjectOutputStream
{
    public AppendableObjectOutputStream(OutputStream out) throws IOException {
        super(out);
        reset();    // makes the reader forget the handles of the earlier sessions (safe for objects with repeated texts)
    }

    @Override
    protected void writeStreamHeader() throws IOException {

    }
}
