/**
 * TODO - add description
 *
 * @author simon.kohout
 * @since 25.05.2021
 */
Ext.define('PSAFS.view.customer.care.utils.CustomerAreaAssignmentController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerAreaAssignmentController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerAreaAssigmentITOModel',
		'PSAFS.modelGen.customer.CustomerAreaAssigmentOTOModel',
		'PSAFS.modelGen.customer.CustomerSalesAreaItemITOModel',
		'PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel',
		'PSAFS.modelGen.system.KamDistrictAssigmentOTOModel'
	],

	uses: [
		'BC.utils.ResourceUtils'
	],


	onPreferredKamSalesAreaSelect: function (combo, record) {
		const me = this,
			vm = me.getViewModel(),
			m = PSAFS.modelGen.system.KamDistrictAssigmentOTOModel.metadata;

		vm.set('customerAreaAssigmentData.' + PSAFS.modelGen.customer.CustomerAreaAssigmentOTOModel.metadata.responsibleKamUserName.name, record.get(m.responsibleUserName.name));

	},

	onKamSalesAreaTypeChange: function (component, record) {
		const vm = this.getViewModel(),
			/**
			 * @type {PSAFS.customer.CustomerAreaAssigmentOTO}
			 */
			data = vm.get('customerAreaAssigmentData'),
			mCustomerAreaAssigment = PSAFS.modelGen.customer.CustomerAreaAssigmentOTOModel.metadata,
			/**
			 * @type { PSAFS.system.SalesAreaAssigmentOTO}
			 */
			preferredKamDistrict = data.preferredKamDistrict,
			/**
			 * @type { PSAFS.system.SalesAreaAssigmentOTO}
			 */
			kamDistrict = data.kamDistrict;


		if (record && record.id === PSAFS.EnumMetadata.system.SalesAreaAssigmentType.constants.MANUALLY.name) {
			vm.set('customerAreaAssigmentData.' + mCustomerAreaAssigment.responsibleKamUserName.name, preferredKamDistrict ? preferredKamDistrict.responsibleUserName : null);
		} else {
			vm.set('customerAreaAssigmentData.' + mCustomerAreaAssigment.responsibleKamUserName.name, kamDistrict ? kamDistrict.responsibleUserName : null);
		}

	},

	onGenerateKAMSalesReport: function () {
		const vm = this.getViewModel();

		BC.utils.ResourceUtils.generateAndDownloadFile({
			tContext: vm.get('tContext'),
			context: { mandantContext: vm.get('mandantContext') },
			requestConfig: {
				url: 'system/generateKamSalesAreaReport.json',
				params: {
					marketId: vm.get('marketId')
				}
			}
		}, true);
	},

	keyValueRenderer: function (val) {
		let text = Ext.isObject(val) ? val.text : val;

		text = text || '';

		return text;
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	createSalesArea: function (component, e) {
		const v = this.getView(),
			dlg = v.getSalesAreaModificationDialog(),
			excludedMarketMandantIdList = this.resolveExcludedMarketMandantIdList();

		dlg.openNewSalesArea(excludedMarketMandantIdList);
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	addAllRemainingDefaultOwners: function(component, e){
		let me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			excludedMarketMandantIdList = this.resolveExcludedMarketMandantIdList(),
			store = vm.getStore('salesAreaStore'),
			params = {
				customerId: vm.get('customerId'),
				excludedCarModelIdList: excludedMarketMandantIdList,
				generateDefaultSalesArea: true
			};
		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readAvailableCustomerSalesAreaMandantList.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
					/** @type{PSAFS.customer.CustomerSalesAreaMandantOTO[]} data */
					let data = result.data;

					if (result.success && data) {
						let customerSalesAreaItems = [];
						data.forEach((areaMandant)=>{
							let areaItem = Ext.create('PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel', areaMandant.customerSalesAreaItem);
							customerSalesAreaItems.push(areaItem);
						})
						store.add(customerSalesAreaItems);
					}
				}
			).always(view.setLoading.bind(view, false))
			.done();
	},

	editSalesArea: function (grid, rowIndex) {
		const v = this.getView(),
			vm = this.getViewModel(),
			record = grid.getStore().getAt(rowIndex),
			excludedMarketMandantIdList = this.resolveExcludedMarketMandantIdList(),
			dlg = v.getSalesAreaModificationDialog();

		if (!record || record.get(PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel.metadata.customerSalesAreaModificationPermissionLevel.name) !== BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
			return;
		}

		dlg.openSalesArea(record, excludedMarketMandantIdList);
		vm.set('selectedSalesArea', record);
	},


	removeSalesArea: function (grid, rowIndex) {
		const vm = this.getViewModel(),
			store = vm.getStore('salesAreaStore'),
			record = store.getAt(rowIndex);

		if (!record || record.get(PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel.metadata.customerSalesAreaDeletionPermissionLevel.name) !== BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
			return;
		}
		store.remove(record);
	},

	resolveExcludedMarketMandantIdList: function () {
		const vm = this.getViewModel(),
			store = vm.getStore('salesAreaStore'),
			storeItems = store.data.items,
			marketMandantIdList = [];


		for (let i = 0; i < storeItems.length; i++) {
			const salesArea = storeItems[i],
				marketMandantId = Ext.isObject(salesArea) ? salesArea.get(PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel.metadata.marketMandantId.name) : null;

			if (marketMandantId != null) {
				marketMandantIdList.push(marketMandantId);
			}
		}
		return marketMandantIdList;
	},

	/**
	 * @param {PSAFS.customer.CustomerSalesAreaItemOTO} updatedRecord
	 */
	onSalesAreaModification: function (updatedRecord) {
		const vm = this.getViewModel(),
			store = vm.getStore('salesAreaStore'),
			record = store.getById(updatedRecord.id);

		if (record) {
			record.set(updatedRecord.data);
		} else {
			store.add(updatedRecord);
		}
	},

	createCustomerAssigmentITO: function () {
		const vm = this.getViewModel(),
			store = vm.getStore('salesAreaStore'),
			storeItems = store.data.items,
			customerSalesAreaList = [];

		let data = this.getViewModel().get('customerAreaAssigmentData') || {},
			/** @type PSAFS.customer.CustomerSalesAreaItemITO */
			customerSalesAreaItemITO;

		for (let i = 0; i < storeItems.length; i++) {
			const salesArea = storeItems[i],
				preferredSalesArea = Ext.isObject(salesArea) ? salesArea.get(PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel.metadata.preferredSalesArea.name) : null;

			customerSalesAreaItemITO = BC.utils.RecordUtils.getByTOMetadata(salesArea, PSAFS.modelGen.customer.CustomerSalesAreaItemITOModel.metadata);
			customerSalesAreaItemITO.marketMandantId = salesArea.get(PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel.metadata.marketMandantId.name);

			if (preferredSalesArea) {
				const salesAreaId = salesArea.get('id'),
					preferredSalesAreaId = BC.utils.RecordUtils.idOf(preferredSalesArea);

				if (salesAreaId === preferredSalesAreaId) {
					customerSalesAreaItemITO.preferredSalesAreaId = salesAreaId;
				}
			}
			customerSalesAreaList.push(customerSalesAreaItemITO);
		}

		/** @type PSAFS.customer.CustomerAreaAssigmentITO*/
		const ito = BC.utils.RecordUtils.getByTOMetadata(data, PSAFS.modelGen.customer.CustomerAreaAssigmentITOModel.metadata);
		ito.customerSalesAreaList = customerSalesAreaList;

		return ito;
	},

	doAdditionalValidation: function () {
		const vm = this.getViewModel(),
			store = vm.getStore('salesAreaStore'),
			salesAreaPermission = vm.get(PSAFS.modelGen.customer.CustomerAreaAssigmentOTOModel.metadata.customerCareSalesAreaFieldsPermissionLevel.name);

		if (salesAreaPermission === BC.utils.BehaviorUtils.behaviors.ENABLED.name && store.data.items.length < 1) {
			BC.utils.MessageUtils.showWarning(PSAFS.i18n.text.customer.care.msg.NOSALESAREA);
			return false;
		}
		return true;
	}

});