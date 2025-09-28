public class SocialMediaFactory {

    public static Post createPost(String postType) {
        return switch (postType.toLowerCase()) {
            case "video" -> new VideoPost();
            case "image" -> new ImagePost();
            case "text" -> new TextPost();
            case "link" -> new LinkPost();
            default -> throw new IllegalArgumentException("Invalid post type");
        };
    }
}
