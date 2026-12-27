package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.datasource.DataSource;
import java.io.IOException;
public final class PlaceholderDataSource implements DataSource {
    public static final PlaceholderDataSource INSTANCE = new PlaceholderDataSource();
    public static final DataSource.Factory FACTORY = new DataSource.Factory() {
        @Override
        public final DataSource createDataSource() {
            return PlaceholderDataSource.$r8$lambda$HDM3559DY8vWpsat317RpDbLVt0();
        }
    };

    public static PlaceholderDataSource $r8$lambda$HDM3559DY8vWpsat317RpDbLVt0() {
        return new PlaceholderDataSource();
    }

    @Override
    public void addTransferListener(TransferListener transferListener) {
    }

    @Override
    public void close() {
    }

    @Override
    public Uri getUri() {
        return null;
    }

    private PlaceholderDataSource() {
    }

    @Override
    public long open(DataSpec dataSpec) throws IOException {
        throw new IOException("PlaceholderDataSource cannot be opened");
    }

    @Override
    public int read(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException();
    }
}
