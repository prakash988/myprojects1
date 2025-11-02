package com.bcpraha.prj.hdsm.bl.core.system;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.hdsm.common.to.system.BCcgdNachrichtOTO;
import com.bcpraha.prj.hdsm.common.to.system.BCiNachrichtITO;
import com.bcpraha.prj.hdsm.common.to.system.BCiNachrichtOTO;
import com.bcpraha.prj.hdsm.dal.dao.system.BCiNachrichtDAO;
import com.bcpraha.prj.hdsm.dal.eo.system.BCcNachrichtEO;

/**
 * <p>
 * Title: {@link BCcNachrichtCore}
 * </p>
 * <p>
 * Description: BCcNachrichtCore
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 7/1/2020 8:38 AM
 */
@Service
public class BCcNachrichtCore implements BCiNachrichtCore {

	@Autowired
	private BCiNachrichtDAO nachrichtDAO;

	@Override
	public String getHomeNachricht() {
		return nachrichtDAO.getHomeNachricht();
	}

	@Override
	public BCiNachrichtOTO getNachricht() {

		BCcNachrichtEO eo = nachrichtDAO.getNachricht();
		if (eo != null)
		{
			BCcgdNachrichtOTO oto = new BCcgdNachrichtOTO();
			oto.setIdNachricht(eo.getIdNachricht());
			oto.setIstHomeNachricht(eo.getIstHomeNachricht());
			oto.setNachrichtText(eo.getNachrichtText());

			return  oto;
		}

		return null;
	}

	@Override
	public void saveNachricht(BCiNachrichtITO aNachrichtITO) {
		BCcNachrichtEO eo = nachrichtDAO.getNachricht();
		eo.setIstHomeNachricht(aNachrichtITO.getIstHomeNachricht());
		eo.setNachrichtText(aNachrichtITO.getNachrichtText());
		nachrichtDAO.saveNachricht(eo);
	}
}
