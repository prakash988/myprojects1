package com.bcpraha.prj.psafs.dal.eo.system;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCiTransactionalDataEO}
 * </p>
 * <p>
 * Description: Transactional data EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.12.2021 8:58
 */
public interface BCiTransactionalDataEO {

	/**
	 * @return original change date
	 */
	Date getOriginalChangeDate();

	/**
	 * @param aOriginalChangeDate original change date
	 */
	void setOriginalChangeDate(Date aOriginalChangeDate);

	/**
	 * @return original change timestamp
	 */
	default Long getOriginalChangeTimestamp() {
		Date originalChangeDate = getOriginalChangeDate();
		if (originalChangeDate == null) {
			return null;
		}
		else {
			return originalChangeDate.getTime();
		}
	}

	/**
	 * @param aOriginalChangedTimestamp original change timestamp to set
	 */
	default void setOriginalChangeTimestamp(Long aOriginalChangedTimestamp) {
		Date originalChangeDate = aOriginalChangedTimestamp == null ? null : new Date(aOriginalChangedTimestamp);
		setOriginalChangeDate(originalChangeDate);
	}

}
