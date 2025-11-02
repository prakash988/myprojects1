package com.bcpraha.prj.psafs.bl.common.util;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Date;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.cipher.BCsCipherUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.common.BCiEmailSupportLinkData;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportLinkDataType;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCsEmailSupportUtils}
 * </p>
 * <p>
 * Description: E-mail support utils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 10. 3. 2014 15:42:10
 * @version $Rev$
 */
public final class BCsEmailSupportUtils {

	private static final String CIPHER_KEY = "1kEy2KeY";
	private static final String CIPHER_ALG = "DES";
	private static final Charset DEFAULT_CHARSET = StandardCharsets.UTF_8;
	private static final String DELIMITER_REGEX_SAFE = "\\|\\|";
	private static final String DELIMITER = "||";

	/**
	 * Constructs {@link BCsEmailSupportUtils}
	 */
	private BCsEmailSupportUtils() {}

	/**
	 * Validates whether the date is too old not to pass as a sent-at date of an opt-in email
	 * 
	 * @param aSentAt the date to validate
	 * @param aValidityDaysTimeSpan the time-span the date is valid for [days]
	 * @param aRaiseException indicates whether an exception ought to be raised in case the date does
	 *        not pass the validation
	 * @return <code>true</code> if the date passes the validation, <code>false</code> otherwise. If
	 *         the <code>aRaiseException</code> argument is set to <code>true</code>, an exception
	 *         will be raised instead
	 */
	public static boolean validateOptInEmailTimeSpan(Date aSentAt, Integer aValidityDaysTimeSpan, boolean aRaiseException) {

		if (aValidityDaysTimeSpan == null) {
			throw new IllegalArgumentException("The day validity timespan has to be specified!");
		}

		long timeSpanMillis = System.currentTimeMillis() - aSentAt.getTime();

		if ((double) timeSpanMillis / (double) BCsDateTimeUtils.MILLISECONDS_PER_DAY > aValidityDaysTimeSpan
				* BCsDateTimeUtils.MILLISECONDS_PER_DAY) {
			if (aRaiseException) {
				throw new BCxInvalidDataException("The sent-at date is too far in the past to be valid! SentAtDate: [" + aSentAt
						+ "], DaysValidityTimeSpan: [" + aValidityDaysTimeSpan + "]");
			}
			return false;
		}
		return true;
	}

	/**
	 * Encodes a data ID value into a string using default ciphering algorithm and default charset
	 * 
	 * @param aDataId data ID to encode
	 * @return encoded String
	 */
	public static String encodeDataId(BCcDataId aDataId) {

		String result;
		try {
			result = BCsCipherUtils.encryptString(aDataId.getValue(), CIPHER_KEY.getBytes(DEFAULT_CHARSET), CIPHER_ALG, DEFAULT_CHARSET);
		}
		catch (Exception e) {
			throw new IllegalArgumentException("DataId encoding failed! See inner exception for detail...", e);
		}

		return result;
	}

	/**
	 * Encodes a string value into a data ID using default ciphering algorithm and default charset
	 * 
	 * @param aEncodedString a string to decode
	 * @return decoded data ID
	 */
	public static BCcDataId decodeDataId(String aEncodedString) {

		BCcDataId result;
		try {
			String res = BCsCipherUtils.decryptString(aEncodedString, CIPHER_KEY.getBytes(DEFAULT_CHARSET), CIPHER_ALG, DEFAULT_CHARSET);
			result = new BCcDataId(res);
		}
		catch (Exception e) {
			throw new IllegalArgumentException("DataId decoding failed! See inner exception for detail...", e);
		}

		return result;
	}

	/**
	 * Parsed encoded link string into a data container object using default charset (UTF-8)
	 * 
	 * @param aString string to parse
	 * @return parsed object
	 */
	public static BCiEmailSupportLinkData parseLinkData(String aString) {
		return parseLinkData(aString, DEFAULT_CHARSET);
	}

	/**
	 * Parsed encoded link string into a data container object
	 * 
	 * @param aString string to parse
	 * @param aCharset charset to use
	 * @return parsed object
	 */
	public static BCiEmailSupportLinkData parseLinkData(String aString, Charset aCharset) {

		BCiEmailSupportLinkData linkData;

		try {
			String linkString = BCsCipherUtils.decryptString(aString, CIPHER_KEY.getBytes(DEFAULT_CHARSET), CIPHER_ALG, aCharset);
			String[] split = linkString.split(DELIMITER_REGEX_SAFE, 10);
			int i = 0;

			String mandantString = split[i++];
			String userIdString = split[i++];
			String userRoleString = split[i++];
			String ldtString = split[i++];
			String dataIdString = split[i++];
			String mailString = split[i++];
			String stString = split[i++];
			String millisString = split[i];

			linkData = new BCcEmailSupportLinkData(
					StringUtils.isEmpty(mandantString) ? null : BCnMandant.findItem(mandantString),
					StringUtils.isEmpty(userIdString) ? null : new BCcDataId(userIdString),
					StringUtils.isEmpty(userRoleString) ? null : BCnUserRole.findItem(userRoleString),
					StringUtils.isEmpty(ldtString) ? null : BCnEmailSupportLinkDataType.findItem(ldtString),
					StringUtils.isEmpty(dataIdString) ? null : new BCcDataId(dataIdString),
					mailString,
					StringUtils.isEmpty(stString) ? null : BCnEmailSupportType.findItem(stString),
					StringUtils.isEmpty(millisString) ? null : Long.parseLong(millisString));

		}
		catch (Exception e) {
			throw new IllegalArgumentException("Link data parsing failed! See inner exception for detail...", e);
		}

		return linkData;
	}

	/**
	 * Encodes the link data container object into a string using default charset (UTF-8)
	 * 
	 * @param aLinkData data to encode
	 * @return encoded string
	 */
	public static String encodeLinkData(BCiEmailSupportLinkData aLinkData) {
		return encodeLinkData(aLinkData, DEFAULT_CHARSET);
	}

	/**
	 * Encodes the link data container object into a string
	 * 
	 * @param aLinkData data to encode
	 * @param aCharset charset to use
	 * @return encoded string
	 */
	public static String encodeLinkData(BCiEmailSupportLinkData aLinkData, Charset aCharset) {
		return encodeLinkData(
				aLinkData.getMandant(),
				aLinkData.getUserId(),
				aLinkData.getUserRole(),
				aLinkData.getLinkDataType(),
				aLinkData.getDataId(),
				aLinkData.getEmail(),
				aLinkData.getSupportType(),
				aLinkData.getCreateTimeMillis(),
				aCharset);
	}

	/**
	 * Encodes the link data into a string using default charset (UTF-8)
	 * 
	 * @param aMandant mandant
	 * @param aUserId user ID
	 * @param aUserRole user role
	 * @param aLinkDataType link data type
	 * @param aDataId data ID
	 * @param aEmail email
	 * @param aSupportType support type
	 * @param aCreateTimeMillis creation time millis
	 * @return encoded string
	 */
	public static String encodeLinkData(
			BCnMandant aMandant,
			BCcDataId aUserId,
			BCnUserRole aUserRole,
			BCnEmailSupportLinkDataType aLinkDataType,
			BCcDataId aDataId,
			String aEmail,
			BCnEmailSupportType aSupportType,
			Long aCreateTimeMillis) {

		return encodeLinkData(aMandant, aUserId, aUserRole, aLinkDataType, aDataId, aEmail, aSupportType, aCreateTimeMillis, DEFAULT_CHARSET);
	}

	/**
	 * Encodes the link data into a string
	 * 
	 * @param aMandant mandant
	 * @param aUserId user ID
	 * @param aUserRole user role
	 * @param aLinkDataType link data type
	 * @param aDataId data ID
	 * @param aEmail email
	 * @param aSupportType support type
	 * @param aCreateTimeMillis creation time millis
	 * @param aCharset charset
	 * @return encoded string
	 */
	public static String encodeLinkData(
			BCnMandant aMandant,
			BCcDataId aUserId,
			BCnUserRole aUserRole,
			BCnEmailSupportLinkDataType aLinkDataType,
			BCcDataId aDataId,
			String aEmail,
			BCnEmailSupportType aSupportType,
			Long aCreateTimeMillis,
			Charset aCharset) {

		String mandant = aMandant == null ? StringUtils.EMPTY : aMandant.getItemCode();
		String userId = aUserId == null ? StringUtils.EMPTY : aUserId.getValue();
		String userRole = aUserRole == null ? StringUtils.EMPTY : aUserRole.getItemCode();
		String linkDataType = aLinkDataType == null ? StringUtils.EMPTY : aLinkDataType.getItemCode();
		String dataId = aDataId == null ? StringUtils.EMPTY : aDataId.getValue();
		String email = StringUtils.isEmpty(aEmail) ? StringUtils.EMPTY : aEmail;
		String supportType = aSupportType == null ? StringUtils.EMPTY : aSupportType.getItemCode();
		String millis = aCreateTimeMillis == null ? StringUtils.EMPTY : aCreateTimeMillis.toString();

		String linkString = mandant + DELIMITER + userId + DELIMITER + userRole + DELIMITER + linkDataType + DELIMITER + dataId + DELIMITER
				+ email + DELIMITER + supportType + DELIMITER + millis;

		String result;

		try {
			result = BCsCipherUtils.encryptString(linkString, CIPHER_KEY.getBytes(DEFAULT_CHARSET), CIPHER_ALG, aCharset);
		}
		catch (Exception e) {
			throw new IllegalArgumentException("Link data encoding failed! See inner exception for detail...", e);
		}

		return result;
	}

	private static class BCcEmailSupportLinkData implements BCiEmailSupportLinkData {

		private final BCnMandant mandant;
		private final BCcDataId userId;
		private final BCnUserRole userRole;
		private final BCnEmailSupportLinkDataType linkDataType;
		private final BCcDataId dataTypeId;
		private final String mail;
		private final BCnEmailSupportType supportType;
		private final Long createTimeMillis;

		/**
		 * Constructs {@link BCcEmailSupportLinkData}
		 */
		BCcEmailSupportLinkData(
				BCnMandant aMandant,
				BCcDataId aUserId,
				BCnUserRole aUserRole,
				BCnEmailSupportLinkDataType aLinkDataType,
				BCcDataId aDataTypeId,
				String aMail,
				BCnEmailSupportType aSupportType,
				Long aCreateTimeMillis) {

			mandant = aMandant;
			userId = aUserId;
			userRole = aUserRole;
			linkDataType = aLinkDataType;
			dataTypeId = aDataTypeId;
			mail = aMail;
			supportType = aSupportType;
			createTimeMillis = aCreateTimeMillis;
		}

		/**
		 * @return the mandant
		 */
		@Override
		public BCnMandant getMandant() {
			return mandant;
		}

		/**
		 * @return the userId
		 */
		@Override
		public BCcDataId getUserId() {
			return userId;
		}

		/**
		 * @return the userRole
		 */
		@Override
		public BCnUserRole getUserRole() {
			return userRole;
		}

		/**
		 * @return the linkDataType
		 */
		@Override
		public BCnEmailSupportLinkDataType getLinkDataType() {
			return linkDataType;
		}

		/**
		 * @return the dataTypeId
		 */
		@Override
		public BCcDataId getDataId() {
			return dataTypeId;
		}

		/**
		 * @return the mail
		 */
		@Override
		public String getEmail() {
			return mail;
		}

		/**
		 * @return the supportType
		 */
		@Override
		public BCnEmailSupportType getSupportType() {
			return supportType;
		}

		@Override
		public Long getCreateTimeMillis() {
			return createTimeMillis;
		}
	}
}
