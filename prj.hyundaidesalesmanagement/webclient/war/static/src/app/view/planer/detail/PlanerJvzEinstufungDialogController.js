/**
 * planer einstufung dialog
 *
 * @author Ladislav Solana
 * @since 14-Feb-19
 */
Ext.define('HDSM.view.planer.detail.PlanerJvzEinstufungDialogController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmPlanerJvzEinstufungDialogController',
	requires: [
		'BC.utils.RequestUtils',
		'BC.utils.RecordUtils',
		'HDSM.modelGen.planer.detail.PlanerModifyJvzITOModel',
		'HDSM.modelGen.vbmonitor.VbMonitorModifyJvzITOModel',
	],

	onRender: function () {
		const vm = this.getViewModel();
		const planerName = vm.get('planerName');
		const metadata = planerName === 'vbMonitor' ? HDSM.modelGen.vbmonitor.VbMonitorModifyJvzITOModel.metadata
			:  HDSM.modelGen.planer.detail.PlanerModifyJvzITOModel.metadata;
		/** @type {HDSM.planer.detail.PlanerBasicInfoOTO} */
		const headerData = vm.get('headerData');
		const headerDataForEinstufung = BC.utils.RecordUtils.getByTOMetadata(headerData.haendlerBasicInfo, metadata);
		vm.set('jvz', headerData.haendlerBasicInfo.jvz);
		vm.set('headerDataForEinstufung', headerDataForEinstufung);
	},

	onCancel: function () {
		this.getView().destroy();
	},

	onSave: function (btn) {
		const me = this;
		const vm = this.getViewModel();
		const dlg = this.getView();
		const planerName = me.getViewModel().get('planerName');
		dlg.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: `${planerName}/modifyJvzEinstufung.json`,
				tContext: vm.get('tContext'),
				params: me.getParams()
			})
			.then(function (result) {
				if (result.success) {
					if(planerName === 'vbMonitor'){
						btn.up('hdsmVbMonitorDetailTab').getController().onRefresh();
					}else{
						btn.up('hdsmPlanerDetailTab').getController().onRefresh();
					}
					dlg.destroy();
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	getParams: function () {
		const vm = this.getViewModel();
		/**     @type HDSM.planer.detail.PlanerModifyJvzITO */
		const params = vm.get('headerDataForEinstufung');
		params.changeTimestamp = new Date().getTime();
		// /* HPTASK Solana 14-Feb-19 15:10  global variable */
		params.idBenutzer = BC.Benutzer.idBenutzer;
		return BC.utils.RequestUtils.encodeRequestParams(params);
	},
});