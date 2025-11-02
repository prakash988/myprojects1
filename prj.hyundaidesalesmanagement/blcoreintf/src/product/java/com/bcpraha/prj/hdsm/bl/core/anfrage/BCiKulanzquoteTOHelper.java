package com.bcpraha.prj.hdsm.bl.core.anfrage;

import java.util.List;

import com.bcpraha.prj.hdsm.common.to.anfrage.BCiAnfrageBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiKulanzquoteBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCigdAnfrageBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCigdKulanzquoteBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCiKulanzquoteTOHelper}
 * </p>
 * <p>
 * Description: Kulanzquote TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valapil
 * @date 29-05-2023 09:53
 */
public interface BCiKulanzquoteTOHelper {
	/**
	 * Fill browse oto b cigd kulanzquote browse view oto.
	 *
	 * @param aKulanzquoteBrowseViewOTO the a kulanzquote browse view oto
	 * @param aBrowseItemList the a browse item list
	 * @param aTotalCount the a total count
	 * @return the b cigd anfrage browse view oto
	 */
	BCigdKulanzquoteBrowseViewOTO fillBrowseOTO(
			BCigdKulanzquoteBrowseViewOTO aKulanzquoteBrowseViewOTO,
			List<BCiKulanzquoteBrowseViewItemOTO> aBrowseItemList,
			Long aTotalCount);
}
