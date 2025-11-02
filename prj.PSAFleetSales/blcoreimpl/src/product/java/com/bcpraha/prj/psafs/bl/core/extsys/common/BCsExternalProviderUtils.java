package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FilenameUtils;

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
	 * @param aSessionUser session user
	 * @param aArchivePath archive path
	 * @param aFilePath file path
	 * @throws IOException exception
	 */
	public static void archive(BCiSessionUser aSessionUser, Path aArchivePath, Path aFilePath) throws IOException {
		if (aArchivePath != null) {
			String fileName = aFilePath.getFileName().toString();

			Path uniqueArchivePath = aArchivePath.resolve(fileName);
			if (Files.exists(uniqueArchivePath)) {
				String baseName = FilenameUtils.getBaseName(fileName);
				String extension = FilenameUtils.getExtension(fileName);
				uniqueArchivePath = aArchivePath.resolve(baseName + "_" + BCsCommonUtils.formatDateTime(
						BCsDateTimeUtils.createCurrentDate(),
						"yyyyMMddHHmmss",
						aSessionUser.getCurrentTimeZone(),
						aSessionUser.getCurrentLocale()) + "." + extension);
			}

			Files.move(aFilePath, uniqueArchivePath);
		}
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
}
