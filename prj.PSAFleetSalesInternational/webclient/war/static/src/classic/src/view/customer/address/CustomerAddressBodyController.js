/**
 * CustomerAddressBodyController
 *
 * @author Sreeraj Rajappan
 * @since 09-01-2018
 */

Ext.define('PSAFS.view.customer.address.CustomerAddressBodyController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerAddressBodyController',

	requires: [
		'BC.component.FormDialogWindow',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'Ext.form.field.Display',
		'Ext.toolbar.Fill',
		'Ext.ux.GMapPanel',
		'PSAFS.EnumMetadata',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.ChangedCustomerAddressDataITOModel',
		'PSAFS.modelGen.customer.CustomerAddressDataOTOModel',
		'PSAFS.modelGen.customer.CustomerBusinessTypeOTOModel',
		'PSAFS.modelGen.customer.CustomerDvlaITOModel',
		'PSAFS.modelGen.customer.CustomerDvlaOTOModel',
	],

	init: function () {
		const me = this;
		this.getViewModel().bind(
			'{customerAddressData}',
			/** @param {PSAFS.customer.CustomerAddressDataOTO} customerAddressData */
			function (customerAddressData) {
				if (customerAddressData && this.getView().googleMaps) {
					me.createGMapView(customerAddressData);
					me.lookupReference('mapHolder').setVisible(true);
				}
				if (customerAddressData && customerAddressData.customerType) {
					me.manageCustomerNationalIdentFieldDescriptor(customerAddressData.fieldDescriptorList, customerAddressData.customerType);
				}

				const zipField = me.lookupReference('zipField');
				let maskRe;
				if (customerAddressData) {
					maskRe = customerAddressData.alphanumericZipCodeSupported ? /[a-zA-Z0-9]/ : /[0-9]/;
				}
				zipField.maskRe = maskRe;

			});
	},

	reloadMap: function () {
		const customerAddressData = this.getViewModel().get('customerAddressData');

		if (customerAddressData && this.getView().googleMaps) {
			this.createGMapView(customerAddressData)
		}
	},

	isFormValid: function (form) {
		let isValid = true,
			fields = form.getForm().getFields();

		fields.each(function (field) {
			if (!field.isHidden || (field.isHidden && !field.isHidden())) {
				isValid = isValid && field.isValid();
			}
		});

		return isValid;
	},

	createChangedCustomerAddressDataITO: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.customer.CustomerAddressDataOTO} customerAddressData
			 */
			customerAddressData = vm.get('customerAddressData');

		if (!me.isFormValid(v)) {
			BC.utils.MessageUtils.showFormIsInvalid({ mandantContext: vm.get('mandantContext') });
			PSAFS.MainTabPanel.getActiveTab().setLoading(false);
			return;
		}
		/**
		 * @type{PSAFS.customer.ChangedCustomerAddressDataITO} params
		 */
		let params = BC.utils.RecordUtils.getByTOMetadata(customerAddressData, PSAFS.modelGen.customer.ChangedCustomerAddressDataITOModel.metadata);
		params['mandantContext'] = vm.get('mandantContext');

		let customerDvlaList = [];
		vm.getStore('customerDvlaStore').getData().items.forEach((item) => {
			let newItem = BC.utils.RecordUtils.getByTOMetadata(item.getData(), PSAFS.modelGen.customer.CustomerDvlaITOModel.metadata);
			if (Ext.isEmpty(newItem.customerDvlaId)) {
				newItem.customerDvlaId = null;
			}
			customerDvlaList.push(newItem);
		});
		params.customerDvlaList = customerDvlaList;

		return params;
	},

	onBusinessCustomerNumberRender: function (val) {
		val = val || '';
		return '<strong>' + val + '</strong>'
	},

	onCustomerCareTypeChange: function (combo, newVal, oldVal) {
		const vm = this.getViewModel(),
			customerId = vm.get('customerId'),
			customerBusinessTypeStore = vm.getStore('customerBusinessTypeStore'),
			customerOriginListStore = vm.getStore('customerOriginListStore');

		if (newVal && oldVal) {
			vm.set('selectedCustomerBusinessType', null);
			vm.set('selectedCustomerOrigin', null);

			if (!Ext.isEmpty(customerBusinessTypeStore)) {
				customerBusinessTypeStore.reload({
					params: {
						customerId: customerId,
						customerCareType: newVal
					}
				})
			}
			if (!Ext.isEmpty(customerOriginListStore)) {
				customerOriginListStore.reload({
					params: {
						customerId: customerId,
						customerCareType: newVal
					}
				})
			}
		}
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {PSAFS.modelGen.customer.CustomerBusinessTypeOTOModel | null} record
	 */
	onCustomerBusinessTypeSelect: function (combo, record) {
		if (record && (combo.hasFocus || combo.picker.hasFocus) && !combo.disabled) {
			const isLeaser = record.get(PSAFS.modelGen.customer.CustomerBusinessTypeOTOModel.metadata.isLeaser.name);
			if (isLeaser !== null) {
				this.getViewModel().set('customerAddressData.leaser', record.get(PSAFS.modelGen.customer.CustomerBusinessTypeOTOModel.metadata.isLeaser.name));
				if (isLeaser === false) {
					this.getViewModel().set('customerAddressData.leaserType', null);
					this.getViewModel().set('customerAddressData.tcoCode', null);
				}
			}
		}
	},

	onLeaserChange: function (checkbox, value) {
		if (checkbox.hasFocus && !value) {
			this.getViewModel().set('customerAddressData.leaserType', null);
			this.getViewModel().set('customerAddressData.tcoCode', null);
		}
	},

	urlRenderer: function (value) {
		if (this.getView().lookupReference('wwwTextField').validate() && !Ext.isEmpty(value)) {
			return '<a href="' + value + '" target="_blank">' + value + '</a>';
		} else {
			return value
		}
	},

	/**
	 * @param {PSAFS.customer.CustomerAddressDataOTO} data
	 */
	createGMapView: function (data) {
		const v = this.getView(),
			geoCoder = new google.maps.Geocoder(),
			location = {},
			mapHolder = v.lookupReference('mapHolder'),
			mapPanel = {
				xtype: 'gmappanel',
				width: 550,
				height: 300,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
				mapOptions: {
					mapTypeId: google.maps.MapTypeId.HYBRID,
					zoom: 10
				}
			},
			mapErrorMessage = {
				xtype: 'displayfield',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll,
				defaultBindProperty: null,
				margin: 25,
				value: '<span style="color: red;">' + PSAFS.i18n.text.common.msg.MISSINGDATAINGOOGLEMAPS + '</span>'
			},
			geoCodeAddr = Ext.String.format('{0} {1}, {2}', data.street, data.streetNumber, data.city),
			title = Ext.String.format('{0} ({1})', data.customerName, geoCodeAddr);

		geoCoder.geocode({
			'address': geoCodeAddr
		}, function (results, status) {
			if (status === google.maps.GeocoderStatus.OK) {

				location.lat = results[0].geometry.location.lat();
				location.lng = results[0].geometry.location.lng();

				var mapData = {
					geoCodeAddr: geoCodeAddr,
					lat: location.lat,
					lng: location.lng,
					marker: {
						title: title
					}
				};

				if (mapHolder.items.length !== 0) {
					mapHolder.items.each(function (item) {
						this.remove(item, true); //remove all items from DOM including error message holder!
					}, mapHolder);
				}
				mapPanel.center = mapData;
				mapHolder.add(mapPanel);

				mapHolder.child('gmappanel').onBoxReady();

			} else {
				if (mapHolder.items.length !== 0) {
					mapHolder.items.each(function (item) {
						this.remove(item, true); //remove all items from DOM including error message holder!
					}, mapHolder);
				}
				//Error handling
				mapErrorMessage.modeBehavior = BC.utils.BehaviorUtils.modeBehaviors.enabledForAll;
				mapHolder.add(mapErrorMessage);
			}
		});

		mapHolder.setLoading(false);
	},

	copyNameOfCustomerIfEmpty: function () {
		const me = this,
			customerNameField = me.lookupReference('customerLegalNameField'),
			commercialNameField = me.lookupReference('customerCommercialNameField');

		if (Ext.isEmpty(commercialNameField.getValue()) && !Ext.isEmpty(customerNameField.getValue())) {
			commercialNameField.setValue(customerNameField.getValue());
		}
	},

	manageCustomerNationalIdentFieldDescriptor: function (fieldDescriptorList, clientTypeValue) {
		const customerNationalIdentFieldName = PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerNationalIdent.name;
		let fd;

		for (let i = 0; i < fieldDescriptorList.length; i++) {
			if (fieldDescriptorList[i].fieldName === customerNationalIdentFieldName) {
				fd = fieldDescriptorList[i];
				break;
			}
		}
		if (!fd) {
			fd = {
				fieldName: customerNationalIdentFieldName,
				mandatory: false,
				recommended: false,
				message: null
			}
			fieldDescriptorList.push(fd);
		}

		const clientTypeId = BC.utils.RecordUtils.idOf(clientTypeValue);
		if (clientTypeId === PSAFS.EnumMetadata.customer.CustomerType.constants.CUSTOMER.name) {
			fd.mandatory = true;
			fd.recommended = false;
		} else if (clientTypeId === PSAFS.EnumMetadata.customer.CustomerType.constants.PROSPECTIVE_CUSTOMER.name) {
			fd.mandatory = false;
			fd.recommended = true;
		} else {
			fd.mandatory = false;
			fd.recommended = false;
		}

		const nationalIdField = this.lookupReference('customerNationalIdentTextField');
		nationalIdField.setAllowBlank(!fd.mandatory);
		if (fd.recommended) {
			nationalIdField.addCls('psafs-recommended-field');
		} else {
			nationalIdField.removeCls('psafs-recommended-field');
		}

		return fd;
	},

	/**
	 *
	 * @param {Ext.form.field.ComboBox} cmp
	 * @param value
	 */
	onClientTypeComboChange: function (cmp, value) {
		this.manageCustomerNationalIdentFieldDescriptor(this.getViewModel().get('customerAddressData.fieldDescriptorList'), value);
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onCustomerCareTypeButton: function (component, e) {
		const v = this.getView(),
			vm = this.getViewModel(),
			dlg = v.getCustomerCareTypeModificationDialog();

		dlg.openCustomerCareTypeModification(vm.get('customerId'), BC.utils.RecordUtils.idOf(vm.get('selectedCustomerCareType')));
	},

	customerDvlaDialog: function () {
		const me = this,
			vm = me.getViewModel();
		return {
			xtype: 'bcFormDialogWindow',
			title: PSAFS.i18n.text.customer.address.CustomerAddressBodyController.customerDvlaDialog.TITLE,
			resizable: false,
			resetOnShow: true,
			closable: false,
			modal: true,
			height: 130,
			width: 400,
			form: {
				bindToRecord: null,
				bbar: [
					'->',
					PSAFS.component.Button.createButtonOk({
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
						formBind: true,
						handler: function (button) {
							const dialog = button.up('bcFormDialogWindow'),
								customerDvlaStore = vm.getStore('customerDvlaStore'),
								newValue = dialog.getForm().getValues();

							const newRecord = customerDvlaStore.insert(0, newValue);

							if (newRecord) {
								vm.set('customerDvlaGridSelection', newRecord)
							}
							dialog.destroy();
						}
					}),
					PSAFS.component.Button.createButtonClose({
						modeBehavior: null,
						handler: function (button) {
							button.up('bcFormDialogWindow').destroy();
						}
					})
				],
				items: [
					{
						xtype: 'bcTextField',
						fieldLabel: PSAFS.i18n.text.customer.address.CustomerAddressBodyController.customerDvlaDialog.field.DVLACODE,
						metadata: PSAFS.modelGen.customer.CustomerDvlaOTOModel.metadata.dvlaCode,
						defaultBindProperty: null,
						labelWidth: 160,
						flex: 1
					}
				]
			}
		};
	},

	onNewCustomerDvla: function () {
		const me = this,
			v = me.getView();
		let dlg = v.up('[isSlaveTab]').add(me.customerDvlaDialog());
		dlg.show();
	},

	onRemoveCustomerDvla: function () {
		const me = this,
			vm = me.getViewModel();
		vm.getStore('customerDvlaStore').remove(vm.get('customerDvlaGridSelection'));
		vm.set('customerDvlaGridSelection', null);
	},

	onCustomerDvlaBeforeCellEdit: function () {
		return this.getViewModel().get('addressSlaveTabMode') !== BC.utils.BehaviorUtils.modes.view;
	}
});