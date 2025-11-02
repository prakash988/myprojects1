/**
 * Customer Profile Body Controller
 *
 * @author petr.darbujan
 * @since 05.03.2018
 */
Ext.define('PSAFS.view.customer.profile.CustomerProfileBodyController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerProfileBodyController',

	requires: [
		'BC.component.form.NumberField',
		'BC.utils.ClassicGridUtils',
		'BC.utils.ComponentConstants',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerCarPoolProfileITOModel',
		'PSAFS.modelGen.customer.CustomerCarPoolProfileLeaserItemITOModel',
		'PSAFS.modelGen.customer.CustomerCarPoolProfileLeaserItemOTOModel',
		'PSAFS.modelGen.customer.CustomerCarPoolSegmentItemOTOModel',
		'PSAFS.view.customer.profile.scoringInfo.CustomerScoringInfo'
	],

	uses: [
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.customer.ChangedCustomerProfileDataITOModel'
	],

	/**
	 * @private
	 * @property {string}
	 */
	TOTAL_NAME: "total",

	/** @param {PSAFS.customer.CustomerProfileDataOTO} data     */
	setCustomerProfileData: function (data) {
		const vm = this.getViewModel(),
			v = this.getView();

		vm.set('customerProfileData', data);
		vm.set('fieldDescriptorList', data.fieldDescriptorList);
		vm.set('customerCarPoolProfileData', data.customerCarPoolProfile);
		vm.set('customerCarPoolProfileFieldDescriptorList', data.customerCarPoolProfile.fieldDescriptorList);
		if (vm.getStore('yearComboStore')) {
			vm.getStore('yearComboStore').loadRawData(data.customerCarPoolProfile.availableYearList, false);
			vm.set('yearComboSelect', vm.getStore('yearComboStore').queryRecords('text', data.customerCarPoolProfile.year.toString())[0]);
		}

		const vehicleSegmentStore = vm.getStore('vehicleSegmentStore');
		if (vehicleSegmentStore) {
			vehicleSegmentStore.removeAll();
		}
		this.refreshCarPoolGrid(data.customerCarPoolProfile);


		if (BC.utils.BehaviorUtils.isEnabled(data.customerScoringInfoViewingPermissionLevel)) {
			const customerScoringInfo = v.down('psafsCustomerScoringInfo');
			if (customerScoringInfo) {
				customerScoringInfo.destroy();
			}
			v.add({
				xtype: 'psafsCustomerScoringInfo',
				viewModel: {
					data: {
						customerScoringInfo: data.customerScoringInfo
					}
				},
			})
		}

		vm.notify();
		vm.getView().isValid();
	},


	onBeforeCellEdit: function (plugin, cell) {
		if (this.getViewModel().get('profileSlaveTabMode') === BC.utils.BehaviorUtils.modes.view) {
			return false;
		}
		if (cell.field === this.TOTAL_NAME) {
			let rowSum = 0;
			for (var ident in cell.record.data.carCountMap) {
				if (ident !== this.TOTAL_NAME && cell.record.data.hasOwnProperty(ident)) {
					rowSum += cell.record.data[ident];
				}
			}
			if (rowSum) {
				return false;
			}
		}
	},

	updateCellSumValue(identName, sum) {
		const vm = this.getViewModel();
		if (identName === this.TOTAL_NAME) {
			vm.set('totalExactSum', sum);
		} else {
			if (sum) {
				vm.set('estimatedTotalCountModeBehavior' + identName, BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
				this.lookupReference('totalVehicleCountContainer').query('numberfield[ident=' + identName + ']')[0].setValue(sum);
				this.lookupReference('estimatedCarCountContainer').query('numberfield[ident=' + identName + ']')[0].setValue(null);
			} else {
				vm.set('estimatedTotalCountModeBehavior' + identName, BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
				this.lookupReference('totalVehicleCountContainer').query('numberfield[ident=' + identName + ']')[0].setValue(null);
			}
		}
		this.updateEstimatedCarCountField();
	},

	onCellEdit: function (editor) {
		const vm = this.getViewModel(),
			dataIndex = editor.activeColumn.dataIndex,
			vehicleCount = vm.getStore('vehicleSegmentStore').sum(dataIndex),
			totalName = this.TOTAL_NAME;

		if (editor.activeRecord.hasOwnProperty('previousValues') && editor.activeRecord.previousValues.hasOwnProperty(dataIndex) && editor.activeRecord.data[dataIndex] !== editor.activeRecord.previousValues[dataIndex]) {
			if (dataIndex !== totalName) {
				let rowSum = 0;
				for (var ident in editor.activeRecord.data.carCountMap) {
					if (ident !== totalName && editor.activeRecord.data.hasOwnProperty(ident)) {
						rowSum += editor.activeRecord.data[ident];
					}
				}
				if (rowSum) {
					vm.getStore('vehicleSegmentStore').getRange().find(item => item.data.carSegmentTitle === editor.getActiveRecord().data.carSegmentTitle).set(totalName, rowSum);
				} else {
					vm.getStore('vehicleSegmentStore').getRange().find(item => item.data.carSegmentTitle === editor.getActiveRecord().data.carSegmentTitle).set(totalName, null);
				}

				let totalCount = vm.getStore('vehicleSegmentStore').sum(totalName);
				this.updateCellSumValue(totalName, totalCount);
			}

			this.updateCellSumValue(dataIndex, vehicleCount);
		}
	},

	carPoolProfileLeaserRecalculateTotal: function (store) {
		let me = this,
			vm = me.getViewModel(),
			data = vm.getStore('carPoolProfileLeaserStore').getData();
		if (data.length === 0) {
			vm.set('carPoolProfileLeaserGridTotalCarCount', null);
		} else {
			let totalCarNumber = 0;
			let listLeaserIds = [];
			store.un('datachanged', 'carPoolProfileLeaserRecalculateTotal');
			data.items.forEach((record) => {
				totalCarNumber += record.get('carCount');
				listLeaserIds.push(record.get('leaser').id);
			});
			if (totalCarNumber > 0) {
				data.items.forEach((record) => {
					record.set('carShare', record.get('carCount') / totalCarNumber);
				});
			}
			store.on('datachanged', 'carPoolProfileLeaserRecalculateTotal')
			vm.set('carPoolProfileLeaserGridTotalCarCount', totalCarNumber);
			vm.set('leaserExcludedCustomerIdList', listLeaserIds);
		}
	},

	onLeaserGridNewDialogSave: function (btn) {
		let me = this,
			v = me.getView(),
			vm = me.getViewModel();

		if (Ext.isEmpty(vm.get('carPoolProfileLeaserSelectionDialog.id'))) {
			let params = {
				customerId: vm.get('customerProfileData.customerId'),
				leaserId: vm.get('carPoolProfileLeaserSelectionDialog.' + PSAFS.modelGen.customer.CustomerCarPoolProfileLeaserItemOTOModel.metadata.leaser.name),
				carCount: vm.get('carPoolProfileLeaserSelectionDialog.' + PSAFS.modelGen.customer.CustomerCarPoolProfileLeaserItemOTOModel.metadata.carCount.name)
			};

			let leaserPersonId = vm.get('carPoolProfileLeaserSelectionDialog.' + PSAFS.modelGen.customer.CustomerCarPoolProfileLeaserItemOTOModel.metadata.leaserPerson.name);
			if (leaserPersonId) {
				params.leaserPersonId = leaserPersonId;
			}
			v.setLoading(true);
			BC.utils.RequestUtils
				.ajax({
					url: 'customer/createCustomerCarPoolProfileItem.json',
					params: BC.utils.RequestUtils.encodeRequestParams(params),
					tContext: vm.get('tContext')
				})
				.then(function (result) {
					if (result.success) {
						vm.getStore('carPoolProfileLeaserStore').add(result.data);
						btn.up('bcFormDialogWindow').hide();
					}
				}).always(v.setLoading.bind(v, false))
				.done();
		} else {
			let gridRecord = vm.getStore('carPoolProfileLeaserStore').getById(vm.get('carPoolProfileLeaserSelectionDialog.id'));
			gridRecord.set(PSAFS.modelGen.customer.CustomerCarPoolProfileLeaserItemOTOModel.metadata.leaser.name, vm.get('leaserLegalNameDialogSelect').getData());
			gridRecord.set(PSAFS.modelGen.customer.CustomerCarPoolProfileLeaserItemOTOModel.metadata.leaserPerson.name, Ext.isEmpty(vm.get('leaserPersonNameDialogSelect')) ? null : vm.get('leaserPersonNameDialogSelect').getData());
			gridRecord.set(PSAFS.modelGen.customer.CustomerCarPoolProfileLeaserItemOTOModel.metadata.carCount.name, vm.get('carPoolProfileLeaserSelectionDialog.' + PSAFS.modelGen.customer.CustomerCarPoolProfileLeaserItemOTOModel.metadata.carCount.name));
			btn.up('bcFormDialogWindow').hide();
		}
	},

	onLeaserGridNewDialogClose: function (btn) {
		let dlg = btn.up('bcFormDialogWindow');

		//PDA: There is a systematic problem: this dialogForm is located as child of another form
		// -> hack: we disable all dialog's form fields to be parent form valid   (on dialog show: we have to enable them)
		let fields = dlg.getForm().getForm().getFields();
		fields.each(function (field) {
			field.setDisabled(true);
		});

		dlg.hide();

	},

	onLeaserLegalNameChange: function () {
		this.getViewModel().set('leaserPersonNameDialogSelect', null);
	},

	onCarPoolProfileLeaserGridClick: function (cmp, record) {
		let me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getLeaserGridNewDialogWindow();
		vm.set('leaserLegalNameDialogSelect', record.get('leaser'));
		vm.set('leaserPersonNameDialogSelect', record.get('leaserPerson'));
		vm.set('carPoolProfileLeaserSelectionDialog', record.getData());
		dlg.show();
	},

	carPoolProfileGridRenderer: function (value) {
		if (!Ext.isEmpty(value) && value.hasOwnProperty('text')) {
			return value.text;
		} else {
			return '';
		}
	},

	onLeaserGridAdd: function () {
		let me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getLeaserGridNewDialogWindow();
		vm.set('carPoolProfileLeaserSelectionDialog', null);
		vm.set('leaserLegalNameDialogSelect', null);
		vm.set('leaserPersonNameDialogSelect', null);
		dlg.down('form').reset();
		dlg.show();
	},

	onLeaserGridRemove: function () {
		let me = this,
			vm = me.getViewModel();
		vm.getStore('carPoolProfileLeaserStore').remove(vm.get('carPoolProfileLeaserSelection'));
		me.carPoolProfileLeaserRecalculateTotal();
	},

	/**
	 * @returns {PSAFS.customer.ChangedCustomerProfileDataITO}
	 */
	createChangedCustomerProfileDataITO: function () {
		const me = this,
			vm = me.getViewModel();

		/** @type{PSAFS.customer.CustomerProfileDataOTO} customerProfileData */
		const customerProfileData = vm.get('customerProfileData');

		/**@type {PSAFS.customer.ChangedCustomerProfileDataITO} params */
		const r = BC.utils.RecordUtils.getByTOMetadata(customerProfileData, PSAFS.modelGen.customer.ChangedCustomerProfileDataITOModel.metadata);

		r.financingTypeId = vm.get('financingTypeId');
		if (BC.utils.BehaviorUtils.isEnabled(customerProfileData.customerCarPoolProfile.customerCarPoolProfileDataModificationPermissionLevel)) {
			r.customerCarPoolProfile = BC.utils.RecordUtils.getByTOMetadata(customerProfileData.customerCarPoolProfile, PSAFS.modelGen.customer.CustomerCarPoolProfileITOModel.metadata);

			r.customerCarPoolProfile.customerCarPoolSegmentList = [];
			const store = vm.getStore('vehicleSegmentStore'),
				count = store.getCount(),
				carPoolDescriptionList = customerProfileData.customerCarPoolProfile.carPoolDescriptionList;
			let record, item;

			for (let i = 0; i < count; i++) {
				record = store.getAt(i);
				item = {
					carCountMap: {},
					carSegmentId: record.get('carSegmentId')
				}

				for (let j = 0; j < carPoolDescriptionList.length; j++) {
					item.carCountMap[carPoolDescriptionList[j].ident] = record.get(carPoolDescriptionList[j].ident);
				}
				r.customerCarPoolProfile.customerCarPoolSegmentList.push(item);
			}

			r.customerCarPoolProfile.estimatedCarCountMap = {}
			const fields = this.lookupReference('estimatedCarCountContainer').query('field');
			fields.forEach((field) => r.customerCarPoolProfile.estimatedCarCountMap[field.ident] = field.getValue());

			let customerCarPoolProfileLeaserList = [];
			vm.getStore('carPoolProfileLeaserStore').getData().items.forEach((carPoolRecord) => {
				customerCarPoolProfileLeaserList.push(BC.utils.RecordUtils.getByTOMetadata(carPoolRecord, PSAFS.modelGen.customer.CustomerCarPoolProfileLeaserItemITOModel.metadata));
			});
			r.customerCarPoolProfile.customerCarPoolProfileLeaserList = customerCarPoolProfileLeaserList;

		} else {
			r.customerCarPoolProfile = null;
		}

		return r;
	},

	isVehicleSegmentValid: function (totalEstimatedVehicleCount) {
		const vm = this.getViewModel();
		/** @type{PSAFS.customer.CustomerProfileDataOTO} customerProfileData */
		const customerProfileData = vm.get('customerProfileData');

		if (customerProfileData && customerProfileData.vehicleSegmentMandatory) {
			if (totalEstimatedVehicleCount || customerProfileData.totalVehicleCount.totalVehicleCount || customerProfileData.estimatedVehicleCount.totalVehicleCount) {
				return true;
			} else {
				return false;
			}
		}
		return true;
	},
	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Ext.data.Model} record
	 */
	onYearSelect: function (combo, record) {
		if (combo.hasFocus || (combo.picker && combo.picker.hasFocus)) {
			let year = this.getViewModel().get('customerProfileData.customerCarPoolProfile.year');
			if (Ext.isNumber(year)) {
				year = '' + year;
			}
			if (record && record.get('text') !== year) {
				this.getView().fireEvent('yearchanged', (record) ? record.get('text') : null);
			}
		}
	},

	/**
	 * @param {PSAFS.customer.CustomerCarPoolProfileOTO} carPoolProfile
	 */
	refreshCarPoolGrid: function (carPoolProfile) {

		/**
		 * @type {Ext.grid.Panel | Object}
		 */
		const grid = this.lookupReference('carPoolGrid'),
			vm = this.getViewModel();

		vm.getStore('carPoolProfileLeaserStore').loadRawData(carPoolProfile.customerCarPoolProfileLeaserList);

		//init
		const totalVehicleCountContainer = this.lookupReference('totalVehicleCountContainer');
		totalVehicleCountContainer.removeAll(true);
		const estimatedCarCountContainer = this.lookupReference('estimatedCarCountContainer');
		estimatedCarCountContainer.removeAll(true);
		vm.notify();

		// grid - crate columns dynamically
		const carPoolDescriptionList = carPoolProfile.carPoolDescriptionList,
			newColumns = [],
			estimatedCarCountFields = [],
			totalVehicleCountFields = [];
		let brandEstimatedSum = 0, totalVehicleValue;

		newColumns.push(BC.utils.ClassicGridUtils.getColumnByType({
			text: PSAFS.i18n.text.customer.field.label.SEGMENT,
			tooltip: PSAFS.i18n.text.customer.field.label.SEGMENT,
			metadata: PSAFS.modelGen.customer.CustomerCarPoolSegmentItemOTOModel.metadata.carSegmentTitle,
			cellTooltip: true,
			menuDisabled: true,
			locked: true,
			width: 110,
			cellTooltipRenderer: function (value, record) {
				if (!Ext.isEmpty(record)) {
					let data = record.getData();
					if (!Ext.isEmpty(data) && data.hasOwnProperty('carSegmentTooltip')) {
						return data.carSegmentTooltip;
					}
				}
				return value;
			}
		}));

		for (let i = 0; i < carPoolDescriptionList.length; i++) {
			newColumns.push(BC.utils.ClassicGridUtils.getColumnByType({
				text: carPoolDescriptionList[i].label,
				tooltip: carPoolDescriptionList[i].label,
				metadata: {
					name: carPoolDescriptionList[i].ident,
					dataType: BC.utils.ComponentConstants.dataTypes.integer
				},
				menuDisabled: true,
				showEditIcon: true,
				editor: {
					xtype: 'bcNumberField',
					fieldStyle: 'text-align:center;',
					minValue: 1
				},
				align: 'center',
				summaryType: 'sum',
				renderer: function (value, meta) {      //bcCellEditingPlugin is not adding this class to td, so append class to td.
					if (meta.column.dataIndex !== "total") {
						meta.tdCls += ' bc-editable-cell';
					} else {
						let rowSum = 0;
						for (var ident in meta.record.data.carCountMap) {
							if (ident !== "total" && meta.record.data.hasOwnProperty(ident)) {
								rowSum += meta.record.data[ident];
							}
						}
						if (rowSum === 0) {
							meta.tdCls += ' bc-editable-cell';
						}
					}
					return value;
				},
				width: 90
			}));

			let exactBrandVehicleCount = carPoolProfile.totalCarCountMap[carPoolDescriptionList[i].ident];

			let totalCarCountFieldConfig = {
				xtype: 'bcNumberField',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
				disabled: true,
				ident: carPoolDescriptionList[i].ident,
				emptyText: carPoolDescriptionList[i].ident,
			};

			if (carPoolDescriptionList[i].ident === this.TOTAL_NAME) {
				totalCarCountFieldConfig.bind = { value: '{totalExactValue}' };
				totalVehicleValue = carPoolProfile.totalCarCountMap[carPoolDescriptionList[i].ident];
			} else {
				totalCarCountFieldConfig.value = exactBrandVehicleCount;
			}

			totalVehicleCountFields.push(totalCarCountFieldConfig);

			const estimatedVehicleValue = carPoolProfile.estimatedCarCountMap[carPoolDescriptionList[i].ident];

			let estimatedCarCountFieldConfig = {
				xtype: 'bcNumberField',
				ident: carPoolDescriptionList[i].ident,
				emptyText: carPoolDescriptionList[i].ident,
				minValue: 1,
				disabled: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
				bindOn: 'both',
				bind: {
					modeBehavior: '{estimatedTotalCountModeBehavior' + carPoolDescriptionList[i].ident + '}'
				},
				validator: function (totalEstimatedVehicleCount) {
					let r = (this.lookupController().isVehicleSegmentValid(totalEstimatedVehicleCount))
						? true
						: PSAFS.i18n.text.customer.profile.msg.INVALIDVEHICLESEGMENT;
					if (r !== true) {
						this.markInvalid(r);
					}
					return r;
				}
			};

			if (carPoolDescriptionList[i].ident === this.TOTAL_NAME) {
				estimatedCarCountFieldConfig.value = estimatedVehicleValue;
				estimatedCarCountFieldConfig.bind.value = '{totalEstimatedValue}';
				estimatedCarCountFieldConfig.bind.modeBehavior = '{estimatedTotalCountModeBehaviorTotal}';
				vm.set('initialTotalEstimated', estimatedVehicleValue);
				estimatedCarCountFieldConfig.listeners = {
					'blur': 'userChangedTotalEstimatedField'
				}
			} else {
				estimatedCarCountFieldConfig.value = estimatedVehicleValue;
				estimatedCarCountFieldConfig.listeners = {
					"blur": 'updateEstimatedCarCountField'
				}
				brandEstimatedSum += estimatedVehicleValue;
			}

			estimatedCarCountFields.push(estimatedCarCountFieldConfig);

			if (exactBrandVehicleCount) {
				vm.set('estimatedTotalCountModeBehavior' + carPoolDescriptionList[i].ident, BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
			} else {
				vm.set('estimatedTotalCountModeBehavior' + carPoolDescriptionList[i].ident, BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
			}
		}

		vm.set("totalEstimatedSum", brandEstimatedSum);
		vm.set("totalExactSum", totalVehicleValue);

		if (!brandEstimatedSum && !totalVehicleValue && vm.get('initialTotalEstimated')) {
			vm.set('totalEstimatedValue', vm.get('initialTotalEstimated'));
			estimatedCarCountFields[0].value = vm.get('initialTotalEstimated');
		}

		if (!vm.get('initialTotalEstimated') && totalVehicleValue) {
			totalVehicleCountFields[0].value = totalVehicleValue;
		}


		totalVehicleCountContainer.add(totalVehicleCountFields);
		estimatedCarCountContainer.add(estimatedCarCountFields);

		// grid.enableLocking = true; //it must be set here  (if it is set to "true" during grid.initComponent Ext fails)
		grid.reconfigure(null, newColumns);
		this.decodeCarCountMaps(carPoolProfile.customerCarPoolSegmentList);
		grid.getStore().loadRawData(carPoolProfile.customerCarPoolSegmentList);

		if (grid.normalScrollbarScroller.hasListener('scroll')) {
			this.gridScroll(null, 0);  //onRefresh we need to synchronize both "vehicle count" containers
		} else {
			grid.normalScrollbarScroller.on('scroll', this.gridScroll, this);
			totalVehicleCountContainer.getScrollable().on('scroll', this.gridScroll, this);
			estimatedCarCountContainer.getScrollable().on('scroll', this.gridScroll, this);
		}

	},

	/**
	 * @param {PSAFS.customer.CustomerCarPoolSegmentItemOTO[]} carPoolSegmentItems
	 * @private
	 */
	decodeCarCountMaps: function (carPoolSegmentItems) {
		let item;
		for (let i = 0; i < carPoolSegmentItems.length; i++) {
			item = carPoolSegmentItems[i];
			for (const property in item.carCountMap) {
				item[property] = item.carCountMap[property];
			}
		}
	},

	updateEstimatedCarCountField: function () {
		const vm = this.getViewModel(),
			estimatedTotalFieldsWithoutTotal = this.lookupReference('estimatedCarCountContainer').query('numberfield[ident!=' + this.TOTAL_NAME + ']');
		let totalSum = 0;
		estimatedTotalFieldsWithoutTotal.forEach((field) => totalSum += field.value);
		vm.set('totalEstimatedSum', totalSum);
	},

	userChangedTotalEstimatedField: function (field) {

		this.getViewModel().set('initialTotalEstimated', field.getValue());
	},

	gridScroll: function (cmp, x) {
		const gridScroller = this.lookupReference('carPoolGrid'),
			totalVehicleScroller = this.lookupReference('totalVehicleCountContainer'),
			estimatedCarScroller = this.lookupReference('estimatedCarCountContainer');
		if (cmp !== gridScroller.normalScrollbarScroller) {
			gridScroller.setScrollX(x);
		}
		if (cmp !== totalVehicleScroller) {
			totalVehicleScroller.setScrollX(x);
		}
		if (cmp !== estimatedCarScroller) {
			estimatedCarScroller.setScrollX(x);
		}
	},

	repositionRadioGroup: function (cmp) {
		cmp.getEl().setHeight(30);
		cmp.getEl().setLeft(cmp.getEl().getLeft() - 300);
	}

});