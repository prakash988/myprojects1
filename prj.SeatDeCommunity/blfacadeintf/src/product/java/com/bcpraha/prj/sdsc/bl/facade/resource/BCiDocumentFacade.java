package com.bcpraha.prj.sdsc.bl.facade.resource;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;

/**
 * <p>
 * Title: {@link BCiDocumentFacade}
 * </p>
 * <p>
 * Description: Document facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 16.2.2016 21:28:55
 * @version $Rev: 61 $
 */
@Validated
public interface BCiDocumentFacade {

	/**
	 * Gets document
	 * 
	 * @param aDocumentId Identifier of the document
	 * @return document
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiDocumentOTO getDocument(@NotNull BCcDataId aDocumentId);

	/**
	 * Uploads new document
	 * 
	 * @param aNewDocumentITO Document data
	 * @return Identifier of the uploaded document
	 */
	@NotNull
	BCcDataId uploadDocument(@NotNull @Valid @ValidTO BCiDocumentITO aNewDocumentITO);

}
