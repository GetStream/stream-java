package io.getstream.cloud;

import io.getstream.client.Client;
import io.getstream.client.ImageStorageClient;
import io.getstream.core.options.Crop;
import io.getstream.core.options.Resize;
import java.io.File;
import java.net.URL;
import java.nio.file.FileSystems;
import org.junit.Test;

public class CloudImageStorageClientTest {
  private static final String apiKey =
      System.getenv("STREAM_KEY") != null
          ? System.getenv("STREAM_KEY")
          : System.getProperty("STREAM_KEY");
  private static final String secret =
      System.getenv("STREAM_SECRET") != null
          ? System.getenv("STREAM_SECRET")
          : System.getProperty("STREAM_SECRET");

  @Test
  public void uploadBytes() throws Exception {
    ImageStorageClient client = Client.builder(apiKey, secret).build().images();

    byte[] bytes =
        new byte[] {
          0x42,
          0x4d,
          0x1e,
          0x00,
          0x00,
          0x00,
          0x00,
          0x00,
          0x00,
          0x00,
          0x1a,
          0x00,
          0x00,
          0x00,
          0x0c,
          0x00,
          0x00,
          0x00,
          0x01,
          0x00,
          0x01,
          0x00,
          0x01,
          0x00,
          0x18,
          0x00,
          0x00,
          0x00,
          (byte) 0xff,
          0x00
        };
    URL result = client.upload("test.bmp", bytes).join();
  }

  @Test
  public void uploadFile() throws Exception {
    ImageStorageClient client = Client.builder(apiKey, secret).build().images();

    File file = FileSystems.getDefault().getPath("data", "test.jpg").toFile();
    URL result = client.upload(file).join();
  }

  @Test
  public void delete() throws Exception {
    ImageStorageClient client = Client.builder(apiKey, secret).build().images();

    byte[] bytes =
        new byte[] {
          0x42,
          0x4d,
          0x1e,
          0x00,
          0x00,
          0x00,
          0x00,
          0x00,
          0x00,
          0x00,
          0x1a,
          0x00,
          0x00,
          0x00,
          0x0c,
          0x00,
          0x00,
          0x00,
          0x01,
          0x00,
          0x01,
          0x00,
          0x01,
          0x00,
          0x18,
          0x00,
          0x00,
          0x00,
          (byte) 0xff,
          0x00
        };
    URL result = client.upload("test.bmp", bytes).join();
    client.delete(result).join();
  }

  @Test
  public void processResize() throws Exception {
    ImageStorageClient client = Client.builder(apiKey, secret).build().images();

    URL image =
        new URL(
            "https://stream-cloud-uploads.imgix.net/1736947/images/27794655-c31f-46b2-858a-d90ab382ba51.ci-fixture.jpg?s=0ede4a82a747501270a6e83e88115ce1");
    URL result = client.process(image, new Resize(32, 32, Resize.Type.SCALE)).join();
  }

  @Test
  public void processCrop() throws Exception {
    ImageStorageClient client = Client.builder(apiKey, secret).build().images();

    URL image =
        new URL(
            "https://stream-cloud-uploads.imgix.net/1736947/images/27794655-c31f-46b2-858a-d90ab382ba51.ci-fixture.jpg?s=0ede4a82a747501270a6e83e88115ce1");
    URL result = client.process(image, new Crop(32, 32, Crop.Type.TOP, Crop.Type.LEFT)).join();
  }
}
