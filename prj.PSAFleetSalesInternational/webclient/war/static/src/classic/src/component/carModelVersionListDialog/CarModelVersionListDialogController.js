/**
 * Car Model Version List Dialog Controller
 *
 * @author bretislav.kindl
 * @since 21.04.2022
 */
Ext.define('PSAFS.component.carModelVersionListDialog.CarModelVersionListDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCarModelVersionListDialogController',

	requires: [
		'PSAFS.IconClassMap',
		'PSAFS.modelGen.admin.CarModelVersionBrowseViewOTOModel',
		'PSAFS.modelGen.admin.CarModelVersionItemOTOModel',
		'PSAFS.modelGen.admin.CarModelVersionListDetailOTOModel'
	],

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			url = vm.get('jsonControllerName') + '/readCarModelVersionListDetail.json';

		let params = {
			carModelId: vm.get('carModelId')
		};

		if (!Ext.isEmpty(vm.get('transactionId'))) {
			params.transactionId = vm.get('transactionId');
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.admin.CarModelVersionListDetailOTO} data
				 */
				const data = result.data;
				if (result.success && data) {
					vm.set('carModelVersionListDetailData', data);
					vm.notify();
					vm.set('gridConfig', { gridConfigCode: PSAFS.EnumMetadata.grid.CarModelVersionGridViewType.constants.DEFAULT.name });
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	refreshDialog: function () {
		const me = this,
			vm = me.getViewModel();
		me.onRefresh();
		vm.getStore('gridStore').reload();
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {

		const vm = this.getViewModel(),
			/** @type {PSAFS.admin.CarModelVersionBrowseViewOTO} */
			d = data.data;

		vm.set(PSAFS.modelGen.admin.CarModelVersionBrowseViewOTOModel.metadata.carModelVersionListExportPermissionLevel.name, d.carModelVersionListExportPermissionLevel);
	},

	onClose: function () {
		this.getView().destroy();
	},

	onDefaultVersionRenderer: function (value) {
		if (value) {
			return '<div data-qtip="' + PSAFS.IconClassMap.Boolean.items.true.tooltip + '" class="' + PSAFS.IconClassMap.Boolean.items.true.iconClass + '"></div>';
		}
		return '<div data-qtip="' + PSAFS.IconClassMap.Boolean.items.false.tooltip + '" class="' + PSAFS.IconClassMap.Boolean.items.false.iconClass + '"></div>';
	},

	carModelNameRenderer: function (value) {
		const carModelCode = this.getViewModel().get('carModelVersionListDetailData.' + PSAFS.modelGen.admin.CarModelVersionListDetailOTOModel.metadata.carModelCode.name);
		if (Ext.isEmpty(value)) {
			return '';
		} else {
			return carModelCode + ' - <strong>' + value + '</strong>';
		}
	},

	setAsAverage: function () {
		const selection = this.getViewModel().get('selection');

		if (!Ext.isEmpty(selection)) {
			this.doDefaultVersion(selection.get(PSAFS.modelGen.admin.CarModelVersionItemOTOModel.metadata.carModelVersionId.name));
		}
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onDeselectDefaultVersion: function (component, e) {
		this.doDefaultVersion(null);
	},

	/**
	 * @param {String | null}carModelVersionId
	 */
	doDefaultVersion: function (carModelVersionId) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			selection = vm.get('selection');


		let params = {
			carModelId: vm.get('carModelId'),
			carModelVersionId: carModelVersionId,
			transactionId: vm.get('transactionId'),
			changeTimestamp: vm.get('carModelChangedTimestamp'),
		};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: vm.get('jsonControllerName') + '/modifyDefaultCarModelVersion.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				if (result.success) {
					const store = me.getStore('gridStore');
					for (let i = 0; i < store.getCount(); i++) {
						if (store.getAt(i).get('defaultVersion')) {
							store.getAt(i).set('defaultVersion', false);
						}
					}
					if (carModelVersionId === null) {

						vm.set('defaultVersionAlreadyDeselectedFlag', true);
					} else {
						vm.set('defaultVersionAlreadyDeselectedFlag', false);
						vm.set('carModelVersionListDetailData.defaultCarModelVersionDeselectionPermissionLevel', 'ENABLED');
						selection.set('defaultVersion', true);
					}

					/** @type{PSAFS.protocol.condition.ProtocolBaseConditionCarModelModificationResultOTO} data */
					const data = result.data;
					if (result.data && result.data.currentProtocolBaseConditionCarModelItem) {
						vm.set('carModelVersionListDetailData.currentDefaultCarModelVersionCode', data.currentProtocolBaseConditionCarModelItem.defaultCarModelVersionCode);
						vm.set('carModelVersionListDetailData.currentCarModelVersionName', data.currentProtocolBaseConditionCarModelItem.defaultCarModelVersionName);
						v.fireEvent('datachanged', data.currentProtocolBaseConditionCarModelItem);
					} else {
						vm.set('carModelVersionListDetailData.currentDefaultCarModelVersionCode', (carModelVersionId) ? selection.get('carModelVersionCode') : '');
						vm.set('carModelVersionListDetailData.currentCarModelVersionName', (carModelVersionId) ? selection.get('carModelVersionName') : '');
						v.fireEvent('datachanged');
					}
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	}

});