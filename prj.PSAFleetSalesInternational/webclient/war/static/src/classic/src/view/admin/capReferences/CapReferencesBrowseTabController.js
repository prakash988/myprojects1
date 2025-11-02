/**
 * Cap References Browse Tab Controller
 *
 * @author bretislav.kindl
 * @since 14.02.2022
 */
Ext.define('PSAFS.view.admin.capReferences.CapReferencesBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCapReferencesBrowseTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.admin.CapReferenceBrowseViewOTOModel'
	],

	onRefresh: function () {
		this.reloadGridStore();
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			/** @type {PSAFS.admin.CapReferenceBrowseViewOTO} */
			d = data.data;

		vm.set(PSAFS.modelGen.admin.CapReferenceBrowseViewOTOModel.metadata.capReferenceListExportPermissionLevel.name,
			d.capReferenceListExportPermissionLevel);
	},

	reloadGridStore: function () {
		if (this.getViewModel().getStore('gridStore')) {
			this.getViewModel().getStore('gridStore').reload();
		}
	},

	onOpenDetail: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getCapReferencesDetailDialog(),
			params = {
				externalCarModelVersionId: vm.get('selectedRecord').getId()
			};

		dlg.show();
		vm.set('capReferenceDetailDialogMode', BC.utils.BehaviorUtils.modes.view);
		dlg.setTitle(PSAFS.i18n.text.admin.capReferences.CapReferencesBrowseTab.TITLE + " - " + BC.i18n.text.common.btn.details.LABEL);
		dlg.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'capReferences/readCapReferenceDetailData.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.modelGen.admin.CapReferenceDetailOTOModel}
				 */
				const data = result.data;
				if (result.success && data) {
					vm.set('capReferenceDetailData', data);
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	}
});