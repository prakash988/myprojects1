package com.bcpraha.prj.sdsc.bl.facade.resource;

import com.bcpraha.prj.sdsc.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCiUserTestParameter;


/**
 * <p>Title: {@link BCcDocumentTestParameter}</p>
 * <p>Description: Document test parameter</p>
 * <p>Copyright: Copyright (c) 2016 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 13.6.2016 11:46:22
 * @version $Rev: 403 $
 *
 */
public class BCcDocumentTestParameter extends BCcCommonTestParameter implements BCiDocumentTestParameter {

	private final byte[] documentData;
	private final String documentName;


	/**
	 * Constructs {@link BCcDocumentTestParameter}
	 * @param aUser Test user
	 * @param aDocumentData Document data
	 * @param aDocumentName Document name
	 */
	public BCcDocumentTestParameter(BCiUserTestParameter aUser, byte[] aDocumentData, String aDocumentName) {
		super(aUser);
		documentData = aDocumentData;
		documentName = aDocumentName;
	}

	@Override
	public byte[] getDocumentData() {
		return documentData;
	}

	@Override
	public String getDocumentName() {
		return documentName;
	}

}
