package com.bcpraha.prj.hdsm.common.to.system;

import org.springframework.web.multipart.MultipartFile;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiDokumentInfoITO}
 * </p>
 * <p>
 * Description: TO for transfer of documents from PL to BL. At the moment of creation it is used in
 * I-Vorgang comment - when the comment is created firstly the document is uploaded and signed as
 * temporal. Later (when saving of comment is finished) is this document signed as permanent.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author martin.krcmar
 * @date 17.12.2010 11:07:14
 * @version $Rev$
 */
@PlTO
public interface BCiDokumentInfoITO extends BCiInputDataObject {

	/**
	 * @return the document object
	 */
	MultipartFile getDokument();
}
