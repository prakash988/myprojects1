package com.bcpraha.prj.psafs.bl.core.extsys.common;

import net.sf.jmimemagic.Magic;
import net.sf.jmimemagic.MagicException;
import net.sf.jmimemagic.MagicMatch;
import net.sf.jmimemagic.MagicMatchNotFoundException;
import net.sf.jmimemagic.MagicParseException;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.util.BCsStreamUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCsExternalProviderUtils}
 * </p>
 * <p>
 * Description: external common utils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/23/2019 4:09 PM
 */
public final class BCsExternalProviderUtils {

	/**
	 * @param aSourcePath source path
	 * @param aFilePattern file pattern
	 * @return path set
	 */
	public static Set<Path> resolvePathSet(String aSourcePath, String aFilePattern) {

		Set<Path> sourcePathSet = BCsCommonUtils.getResourcePathSet(aSourcePath);

		Set<Path> pathSet = new TreeSet<>(Comparator.comparing(aPath -> aPath.getFileName().toString()));

		for (Path sourcePath : sourcePathSet) {
			try (DirectoryStream<Path> stream = Files.newDirectoryStream(sourcePath, aFilePattern)) {
				for (Path path : stream) {
					if (!path.getFileName().toString().endsWith(".filepart")) {
						pathSet.add(path);
					}
				}
			}
			catch (IOException e) {
				throw new BCxDataNotFoundException("The provided resource directory could not have been processed! [" + aSourcePath + "]", e);
			}
		}

		return pathSet;
	}

	/**
	 * @param aUseTempDir use temp dir
	 * @param aOperationName working directory path
	 * @param aPathSet original path set
	 * @param aKeepOriginalFile keep original file
	 * @param aSupportedMimeType supported mime type
	 * @param aExceptionHandler exception handler
	 * @return moved path set
	 */
	public static Set<Path> prepareInputFiles(
			boolean aUseTempDir,
			String aOperationName,
			Set<Path> aPathSet,
			boolean aKeepOriginalFile,
			String aSupportedMimeType,
			Consumer<Throwable> aExceptionHandler) {

		if ((!aUseTempDir && StringUtils.isEmpty(aSupportedMimeType)) || aPathSet.isEmpty()) {
			return aPathSet;
		}

		Set<Path> workingPathSet = new HashSet<>();
		Path tempDirectory = null;
		if (aUseTempDir) {
			try {
				tempDirectory = Files.createTempDirectory(aOperationName);
			}
			catch (IOException aE) {
				aExceptionHandler.accept(aE);
				return Collections.emptySet();
			}
		}

		for (Path path : aPathSet) {
			try {
				Path newPath = resolveFinalPath(tempDirectory, path, aKeepOriginalFile);
				boolean valid = validateFile(newPath, aSupportedMimeType, true);
				if (valid) {
					workingPathSet.add(newPath);
				}
				else {
					if (Files.exists(newPath)) {
						Files.delete(newPath);
					}
				}
			}
			catch (Throwable e) {
				aExceptionHandler.accept(e);
			}
		}

		if (tempDirectory != null) {
			tempDirectory.toFile().deleteOnExit();
		}

		return workingPathSet;
	}

	private static Path resolveFinalPath(
			Path aTempDir,
			Path aPath,
			boolean aKeepOriginalFile) throws IOException {

		if (aTempDir == null) {
			return aPath;
		}

		String fileName = aPath.getFileName().toString();
		Path newPath = aTempDir.resolve(fileName);

		if (aKeepOriginalFile) {
			Files.copy(aPath, newPath, StandardCopyOption.REPLACE_EXISTING);
		}
		else {
			Path resultPath = Files.move(aPath, newPath, StandardCopyOption.REPLACE_EXISTING);
			resultPath.toFile().deleteOnExit();
		}
		return newPath;
	}

	private static boolean validateFile(Path aPath, String aSupportedMimeType, boolean aIgnoreEmptyFile)
			throws MagicParseException, MagicException, MagicMatchNotFoundException, IOException {

		if (StringUtils.isEmpty(aSupportedMimeType)) {
			return true;
		}

		byte[] buffer = new byte[1024];
		try (BufferedInputStream is = new BufferedInputStream(loadDataStream(aPath))) {
			int bytes = is.read(buffer);
			if (bytes < 0) {
				if (aIgnoreEmptyFile) {
					return false;
				}
				throw new IllegalArgumentException("File [" + aPath + "] is empty!");
			}
		}

		MagicMatch magicMatch = Magic.getMagicMatch(buffer, false);
		String mimeType = magicMatch.getMimeType();
		if (!StringUtils.equalsIgnoreCase(aSupportedMimeType, mimeType)) {
			throw new IllegalArgumentException("Unsupported file type [" + mimeType + "]  !");
		}

		return true;
	}

	/**
	 * @param aSessionUser session user
	 * @param aArchivePath archive path
	 * @param aFilePath file path
	 * @param aKeepOriginalFile keep original file
	 * @throws IOException exception
	 */
	public static void archive(BCiSessionUser aSessionUser, Path aArchivePath, Path aFilePath, boolean aKeepOriginalFile) throws IOException {
		if (aArchivePath != null) {
			String fileName = aFilePath.getFileName().toString();
			Path uniqueArchivePath = resolveUniquePath(aSessionUser, aArchivePath, fileName);
			if (aKeepOriginalFile) {
				Files.copy(aFilePath, uniqueArchivePath, StandardCopyOption.REPLACE_EXISTING);
			}
			else {
				Files.move(aFilePath, uniqueArchivePath, StandardCopyOption.REPLACE_EXISTING);
			}
		}
	}

	/**
	 * Archives data
	 *
	 * @param aSessionUser session user
	 * @param aArchivePath archive path
	 * @param aDocumentOTO document OTO
	 * @throws IOException e
	 */
	public static void archive(BCiSessionUser aSessionUser, Path aArchivePath, BCiDocumentOTO aDocumentOTO) throws IOException {
		if (aArchivePath == null || aDocumentOTO == null || aDocumentOTO.getDocumentData() == null
				|| aDocumentOTO.getDocumentData().length < 1) {
			return;
		}

		String fileName = aDocumentOTO.getDocumentName();
		if (StringUtils.isNotEmpty(aDocumentOTO.getDocumentExtension())) {
			fileName += "." + aDocumentOTO.getDocumentExtension();
		}
		Path filePath = resolveUniquePath(aSessionUser, aArchivePath, fileName);
		FileUtils.writeByteArrayToFile(filePath.toFile(), aDocumentOTO.getDocumentData());
	}

	private static Path resolveUniquePath(BCiSessionUser aSessionUser, Path aPath, String aFileName) {
		Path uniqueArchivePath = aPath.resolve(aFileName);

		if (!Files.exists(uniqueArchivePath)) {
			return uniqueArchivePath;
		}

		String baseName = FilenameUtils.getBaseName(aFileName);
		String extension = FilenameUtils.getExtension(aFileName);
		uniqueArchivePath = aPath.resolve(baseName + "_" + BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMddHHmmss",
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale()) + "." + extension);
		return uniqueArchivePath;
	}

	/**
	 * Formats the duration of the operation (mi:ss,zzz)
	 *
	 * @param aStartMillis start (in milliseconds)
	 * @param aEndMillis end (in milliseconds)
	 * @return formatted operation duration
	 */
	public static String formatOperationDuration(long aStartMillis, long aEndMillis) {

		long durationMillis = aEndMillis - aStartMillis;
		long allSeconds = TimeUnit.MILLISECONDS.toSeconds(durationMillis);

		long minutes = TimeUnit.MILLISECONDS.toMinutes(durationMillis);
		long seconds = allSeconds - TimeUnit.MINUTES.toSeconds(minutes);
		long milliseconds = durationMillis - (TimeUnit.SECONDS.toMillis(allSeconds));

		String operationDurationString = String.format("%d:%02d,%03d", minutes, seconds, milliseconds);

		return operationDurationString;
	}

	/**
	 * @param aImportPath import path
	 * @return loaded input stream
	 */
	public static InputStream loadDataStream(Path aImportPath) {

		InputStream is;
		try {
			is = BCsStreamUtils.loadStream(null, aImportPath.toString(), true);
			return is;
		}
		catch (IOException e) {
			throw new BCxLoadDataException("Data import failed! See inner exception for details...", e);
		}
	}

	/**
	 * Calculates input stream line count
	 *
	 * @param aInputStream input stream count
	 * @return line count
	 * @throws IOException e
	 */
	public static int countStreamLines(InputStream aInputStream) throws IOException {
		aInputStream.mark(Integer.MAX_VALUE);

		LineNumberReader lnr = new LineNumberReader(new InputStreamReader(aInputStream));
		long skipped = lnr.skip(Long.MAX_VALUE);
		if (skipped <= 0) {
			return 0;
		}
		int result = lnr.getLineNumber();
		aInputStream.reset();
		return result;
	}

}
