/**
 * AnfrageAnlass browse tab controller
 *
 * @author jakub.moravec
 * @since 20.07.2020
 */
Ext.define('HDSM.view.anfrageanlass.browse.AnfrageAnlassBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmAnfrageAnlassBrowseTabController',

	uses: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.modelGen.LocalizedEnumOTOModel',
		'BC.utils.RequestUtils',
		'HDSM.modelGen.anfrage.AnfrageAnlassBrowseViewItemOTOModel',
		'HDSM.modelGen.anfrage.AnfrageAnlassBrowseViewOTOModel'
	],

	onResponseData: function (store, result) {
		const metadata = HDSM.modelGen.anfrage.AnfrageAnlassBrowseViewOTOModel.metadata,
			/** @type {HDSM.anfrage.AnfrageAnlassBrowseViewOTO} */
			d = result.data;
		this.getViewModel().set(metadata.anfrageAnlassListExportPermissionLevel.name, d.anfrageAnlassListExportPermissionLevel);
	},

	onOpenDetail: function () {
		const me = this,
			currentRecord = me.getViewModel().get('currentRecord');

		HDSM.view.main.MainTabPanel.openTab(Ext.apply({
			viewModel: {
				data: {
					idAnfrageAnlass: currentRecord.get(HDSM.modelGen.anfrage.AnfrageAnlassBrowseViewItemOTOModel.metadata.idAnfrageAnlass.name)
				}
			}
		}, me.getView().getDetailTabConfig()));
	},

	onNew: function () {
		const me = this;
		HDSM.view.main.MainTabPanel.openTab(Ext.apply({
			viewModel: {
				data: {
					isCopy: true,  // new and copy is the same, only without id
					idAnfrageAnlass: null
				}
			}
		}, me.getView().getDetailTabConfig()));
	},

	onCopy: function () {
		const me = this,
			currentRecord = me.getViewModel().get('currentRecord');

		HDSM.view.main.MainTabPanel.openTab(Ext.apply({
			viewModel: {
				data: {
					isCopy: true,
					idAnfrageAnlass: currentRecord.get(HDSM.modelGen.anfrage.AnfrageAnlassBrowseViewItemOTOModel.metadata.idAnfrageAnlass.name),
					anfrageTypBezeichnung: currentRecord.get(HDSM.modelGen.anfrage.AnfrageAnlassBrowseViewItemOTOModel.metadata.anfrageTypCode.name)[BC.modelGen.LocalizedEnumOTOModel.metadata.id.name]
				}
			}
		}, me.getView().getDetailTabConfig()));
	},

	onRefresh: function () {
		const store = this.getViewModel().getStore('gridStore');
		if (store) {
			store.reload();
		}
	},

	onDelete: function () {
		const me = this,
			view = this.getView(),
			vm = this.getViewModel(),
			/** @type {HDSM.anfrage.AnfrageAnlassBrowseViewItemOTO} */
			currentRecord = me.getViewModel().get('currentRecord'),

			/** @type {HDSM.anfrage.AnfrageAnlassDeleteRequestITO} */
			param = {
				idAnfrageAnlass: currentRecord.get(HDSM.modelGen.anfrage.AnfrageAnlassBrowseViewItemOTOModel.metadata.idAnfrageAnlass.name),
				changeTimestamp: currentRecord.get(HDSM.modelGen.anfrage.AnfrageAnlassBrowseViewItemOTOModel.metadata.changeTimestamp.name),
			};

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT,
			function (choice) {
				if (choice === 'yes') {
					view.setLoading(true);
					BC.utils.RequestUtils
						.ajax({
							url: 'anfrageanlass/deleteAnfrageAnlassDetail.json',
							tContext: vm.get('tContext'),
							params: BC.utils.RequestUtils.encodeRequestParams(param)
						})
						.then(function (result) {
							if (result.success) {
								setTimeout(function () {
									me.onRefresh();
								}, 0);
							}
						})
						.always(view.setLoading.bind(view, false))
						.done();
				}
			}
		);

	},

	onBeforeGeprueftEdit: function (editor, context) {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			/** @type HDSM.anfrage.AnfrageAnlassBrowseViewItemOTO */
			record = context.record.getData(),
			/** @type HDSM.anfrage.AnfrageAnlassGeprueftUpdateRequestITO */
			params = {};

			console.log('onBeforeGeprueftEdit');

		if (record.modifyGeprueftPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			view.setLoading(true);

			params.istGeprueft = !record.istGeprueft;
			params.idAnfrageAnlass = record.idAnfrageAnlass;
			params.changeTimestamp = record.changeTimestamp;

			BC.utils.RequestUtils
				.ajax({
					url: 'anfrageanlass/updateGeprueft.json',
					tContext: vm.get('tContext'),
					params: BC.utils.RequestUtils.encodeRequestParams(params)
				})
				.then(function (result) {
					if (result.success) {
						me.onRefresh();
					}
					view.setLoading(false);
				})
				.done();
		}
		return false;
	},
});