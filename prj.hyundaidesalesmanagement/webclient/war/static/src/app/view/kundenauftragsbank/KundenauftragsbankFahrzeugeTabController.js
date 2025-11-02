Ext.define('HDSM.view.kundenauftragsbank.KundenauftragsbankFahrzeugeTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmKundenauftragsbankFahrzeugeTabViewModel',

	requires: [
	],

	uses: [
		'HDSM.modelGen.kundenauftragsbank.KundenauftragsbankFahrzeugeBrowseViewOTOModel'
	],

	onRender: function () {
		this.getViewModel().notify();
	},

	onRefresh: function () {
		const store = this.getViewModel().getStore('kundenauftragsbankGridStore');
		if (store) {
			store.reload();
		}
	},

	onResponseData: function (store, result) {
		const metadata = HDSM.modelGen.kundenauftragsbank.KundenauftragsbankFahrzeugeBrowseViewOTOModel.metadata;
		/** @type {HDSM.kundenauftragsbank.KundenauftragsbankFahrzeugeBrowseViewOTO} */
		const d = result.data;
		this.getViewModel().set(metadata.kundenauftragsbankFahrzeugeListExportPermissionLevel.name, d.kundenauftragsbankFahrzeugeListExportPermissionLevel);
	},

	standtageSeitFakturierungRenderer: function (value, metaData) {
		if(value > 180) {
			metaData.tdCls += ' redBackground';
		}

		return value;
	},

});