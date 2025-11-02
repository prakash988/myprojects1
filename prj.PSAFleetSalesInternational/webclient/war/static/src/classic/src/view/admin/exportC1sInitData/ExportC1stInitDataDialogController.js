/**
 * Export C1s Init Data Dialog Controller
 *
 * @author bretislav.kindl
 * @since 12.10.2022
 */
Ext.define('PSAFS.view.admin.exportC1sInitData.ExportC1stInitDataDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsExportC1stInitDataDialogController',

	requires: [
		'BC.utils.ResourceUtils'
	],

	onGenerate: function () {
		const me = this,
			vm = me.getViewModel();
		let data = vm.get('dialogData');
		if (Ext.isEmpty(data)) {
			data = {};
		}

		if (Ext.isEmpty(data.isOnlyActiveOrApprovedProtocols)) {
			data.isOnlyActiveOrApprovedProtocols = false;
		}
		BC.utils.ResourceUtils.generateAndDownloadFile({
			refreshType: 'progress',
			context: { mandantContext: vm.get('mandantContext') },
			requestConfig: {
				url: 'admin/readExportC1stInitData.json',
				params: {
					customerCareType: data.customerCareType,
					isOnlyActiveOrApprovedProtocols: data.isOnlyActiveOrApprovedProtocols
				}
			}
		}, true);
	}
});