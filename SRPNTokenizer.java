/**
 * The tokenizer is responsible for dividing the inputted line into smaller
 * strings, also known as tokens, generating a list of them. It is also
 * responsible for identifying the comment markers, and therefore for filtering
 * out the commented part.
 */
public final class SRPNTokenizer {
    private final String delimiter = " ";
    private final Character commentMarker = '#';
    private Boolean isNextComment = false;

    /**
     * This is the entry point of the tokenizer.
     * It returns the list of tokens to be processed afterwards.
     * 
     * @param line The string line.
     * 
     * @return list of tokens.
     */
    public String[] tokenize(final String line) {
        final StringBuilder sb = new StringBuilder();
        final char[] chars = line.toCharArray();
        for (final char c : chars) {
            if (c == this.commentMarker) {
                this.isNextComment = !this.isNextComment;
                continue;
            }
            if (!this.isNextComment) {
                sb.append(c);
            }
        }
        return sb.toString().split(this.delimiter);
    }
}
