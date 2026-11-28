import java.util.Objects;

public class File
{
	private String fileName;
	private String fileType;
	
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		if(fileName == null || fileName.trim().isEmpty())
		{
			throw new IllegalArgumentException("File name cannot be empty");
		}
		this.fileName = fileName;
	}
	
	public String getFileType() {
		return fileType;
	}
	public void setFileType(String fileType) {
		if(fileType == null || fileType.trim().isEmpty())
		{
			throw new IllegalArgumentException("File type cannot be empty");
		}
		this.fileType = fileType;
	}
	
	public File(String fileName, String fileType) {
		setFileName(fileName);
		setFileType(fileType);
	}
	
	@Override
	public String toString()
	{
		return "File: " + fileName + ", type: " + fileType;
	}
	@Override
	public int hashCode() {
		return Objects.hash(fileName, fileType);
	}
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		File other = (File) obj;
		return Objects.equals(fileName, other.fileName) && Objects.equals(fileType, other.fileType);
	}
	
}