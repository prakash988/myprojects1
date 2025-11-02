/**
 * Haendler basisdaten subtab view model
 *
 * @author Jakub Moravec
 * @since 10.8.2020
 * @abstract
 */
Ext.define('HDSM.view.haendler.detail.basisdaten.BasisdatenSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmBasisdatenSubTabViewModel',

	data: {
		/** @type {HDSM.haendler.HaendlerDetailBasisdatenOTO} */
		basisdatenData: null
	}
});
