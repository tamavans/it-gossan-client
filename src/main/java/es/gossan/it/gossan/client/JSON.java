package es.gossan.it.gossan.client;

import java.io.IOException;

import org.threeten.bp.OffsetDateTime;
import org.threeten.bp.format.DateTimeFormatter;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

public class JSON extends es.gossan.it.rest.client.JSON {

    public static class OffsetDateTimeTypeAdapter extends es.gossan.it.rest.client.JSON.OffsetDateTimeTypeAdapter {

        @Override
        public void setFormat(DateTimeFormatter dateFormat) {
            throw new UnsupportedOperationException();
        }

        @Override
        public void write(JsonWriter out, OffsetDateTime date) throws IOException {
            if (date == null) {
                out.nullValue();
            } else {
                out.value(OffsetDateTimeUtils.toEpochMilliseconds(date));
            }
        }

        @Override
        public OffsetDateTime read(JsonReader in) throws IOException {
            switch (in.peek()) {
                case NULL:
                    in.nextNull();
                    return null;
                default:
                    String date = in.nextString();

                    if (date == null || date.equals("")) {
                        return null;
                    } else {
                        return OffsetDateTimeUtils.ofEpochMilliseconds(Long.valueOf(date));
                    }
            }
        }
    }

    @Override
    protected es.gossan.it.rest.client.JSON.OffsetDateTimeTypeAdapter createOffsetDateTimeTypeAdapter() {
        return new OffsetDateTimeTypeAdapter();
    }
}
