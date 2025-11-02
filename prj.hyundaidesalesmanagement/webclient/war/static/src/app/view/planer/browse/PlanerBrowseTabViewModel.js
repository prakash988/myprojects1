/**
 * planer browse tab view model
 *
 * @author vladislav.kostka
 * @since 29.01.2019
 * @abstract
 */
Ext.define('HDSM.view.planer.browse.PlanerBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmPlanerBrowseTabViewModel',

	requires: [
		'HDSM.utils.SchedulerHelper',
		'BC.store.KeyValueStore',
		'BC.store.PrimitiveValueStore'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	constructor: function (cfg) {
		const me = this;
		me.callParent([cfg]);

		const planerType = me.getView().getPlanerType();
		const urlPrefix = HDSM.utils.SchedulerHelper.getPlanerUrlPrefix(planerType);
		if (urlPrefix) {
			me.set('planerName', urlPrefix);
		}
	},

	stores: {
		dealersStore: {
			type: 'bcKeyValueStore',
			addEmptyValue: true,
			tContext: '{tContext}',
			url: '{planerName}/readPlanerBrowseDealers.json'
		}
	},

	data: {
		gridConfigCode: null,
		currentRecord: null,
		planerManualReportPermission: null,
		planerName: null,
		reportButtonLabel: null,
		reportConfirmMessageLabel: null
	}
});