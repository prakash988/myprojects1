package com.bcpraha.prj.psafs.bl.common.to.common;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportLinkDataType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCiEmailSupportEmailDataOTO}
 * </p>
 * <p>
 * Description: Customer mail data OTO to be sent in mail configuration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 10. 3. 2014 11:30:03
 * @version $Rev$
 */
public interface BCiEmailSupportEmailDataOTO extends BCiOutputDataObject {

	/**
	 * @return the date when the email has been sent
	 */
	Date getSentAt();

	/**
	 * @return email address for FROM field
	 */
	String getFrom();

	/**
	 * @return email address for TO field
	 */
	String getTo();

	/**
	 * @return email address for CC field
	 */
	String getCc();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return user ID
	 */
	BCcDataId getUserId();

	/**
	 * @return user role
	 */
	BCnUserRole getUserRole();

	/**
	 * @return link data type
	 */
	BCnEmailSupportLinkDataType getLinkDataType();

	/**
	 * @return ID of the entity this e-mail belongs to
	 */
	BCcDataId getEntityDataId();

	/**
	 * @return ID of the user that sent the e-mail
	 */
	BCcDataId getSentByUserId();

	/**
	 * @return name of the person the e-mail is addressed to
	 */
	String getRecipientName();

	/**
	 * @return formatted street and number
	 */
	String getStreetAndNumber();

	/**
	 * @return formatted street and number
	 */
	String getZipAndCity();
}
