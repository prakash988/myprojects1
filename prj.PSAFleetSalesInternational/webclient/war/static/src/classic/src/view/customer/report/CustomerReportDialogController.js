/**
 * Customer Report Dialog Controller
 *
 * @author bretislav.kindl
 * @since 31.05.2021
 */
Ext.define('PSAFS.view.customer.report.CustomerReportDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerReportDialogController',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.CheckBox',
		'BC.component.form.DateField',
		'BC.component.form.KeyValueCombo',
		'BC.utils.DateUtils',
		'BC.utils.RecordUtils',
		'BC.utils.ResourceUtils',
		'Ext.container.Container',
		'Ext.form.CheckboxGroup',
		'Ext.form.FieldContainer',
		'Ext.form.field.Checkbox',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.i18n',
		'PSAFS.modelGen.bonus.report.BonusReportInfoItemOTOModel',
		'PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel',
		'PSAFS.modelGen.customer.report.CustomerReportITOModel',
		'PSAFS.modelGen.protocol.report.ProtocolReportInfoItemOTOModel'
	],

	uses: [
		'BC.store.KeyValueStore'
	],

	WIDTH: {
		protocol: 240,
		protocoltype: 300
	},

	onLoadDialog: function (customerId, customerReportType) {
		const me = this,
			dlg = me.getView(),
			vm = me.getViewModel();
		vm.set('customerId', customerId);
		vm.set('customerReportType', customerReportType);
		if (customerReportType === PSAFS.EnumMetadata.customer.CustomerReportType.constants.CUSTOMER_LEASER.name) {
			vm.set('reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.customerLeaserFieldPermissionLevel.name, BC.EnumMetadata.permissionLevel.constants.ENABLED.name);
		}
		me.loadData(customerId, customerReportType);
		dlg.show();
	},

	onCustomerLeaserChange: function (combo) {
		const me = this,
			vm = me.getViewModel(),
			leaserCustomerId = BC.utils.RecordUtils.idOf(vm.get('leaserLegalNameDialogSelect'));
		if (combo.hasFocus || (combo.picker && combo.picker.hasFocus)) {
			me.loadData(vm.get('customerId'), vm.get('customerReportType'), leaserCustomerId);
		}
	},

	loadData: function (customerId, customerReportType, leaserCustomerId = null) {
		const me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			url = 'customer/readReportDetail.json',
			params = {
				customerId: customerId,
				customerReportType: customerReportType,
				leaserCustomerId: leaserCustomerId
			};

		dlg.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.customer.report.CustomerReportDetailOTO} data
				 */
				const data = result.data;
				if (result.success && data) {
					me.fixDateFields(data);
					vm.getStore('reportDocumentListStore').loadRawData(data.customerReportDocumentList);
					me.getStore('languageListStore').loadRawData(data.availableLanguageList);
					vm.set('reportData', data);
					vm.set('leaserLegalNameDialogSelect', data.customerLeaser);
					vm.set('customerReportGenerationPermissionLevel',
						data.customerReportGenerationPermissionLevel);
					vm.set('customerLeaserProtocolCarModelVersionReportGenerationPermissionLevel',
						data.customerLeaserProtocolCarModelVersionReportGenerationPermissionLevel);
					me.generateReportPartList(data);
					//
					//
					dlg.center();
				}
				vm.notify();
				vm.set('customerReportPartList', me.createCustomerReportPartList(vm));


			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	/**
	 *
	 * @param {PSAFS.customer.report.CustomerReportDetailOTO} data
	 */
	generateReportPartList: function (data) {
		let me = this,
			vm = me.getViewModel(),
			checkboxGroup = me.lookupReference('reportPartListCheckBoxGroup'),
			availablePartList = data.availableCustomerReportPartList;
		let newItems = [];

		const isPartSelected = function (part) {
			let r = false;
			for (let i = 0; i < data.customerReportPartList.length; i++) {
				if (data.customerReportPartList[i].id === part.id) {
					r = true;
					continue;
				}
			}
			return r;
		};

		checkboxGroup.removeAll();
		availablePartList.forEach((item) => {
			if (item.id === PSAFS.EnumMetadata.customer.CustomerReportPart.constants.PROTOCOL.name) {
				const PROTOCOL_LINE_PADDING = '0 0 0 16';
				let newItem = {
					xtype: 'container',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},

					items: [
						{
							xtype: 'checkbox',
							boxLabel: item.text,
							name: item.id,
							checked: data.protocolList.length > 0,
							listeners: {
								change: 'onProtocolPartListCheckboxChange'
							}
						},
						{
							xtype: 'container',
							layout: 'hbox',

							defaults: {
								padding: '0 0 0 16'
							},
							items: [
								{
									xtype: 'fieldcontainer',
									fieldLabel: PSAFS.i18n.text.view.customer.report.CustomerReportDialog.filter.PERIOD,
									labelAlign: 'top',
									width: this.WIDTH.protocol,
									layout: 'hbox',
									items: [
										{
											xtype: 'bcDateField',
											metadata: PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.protocolValidSince,
											reference: 'protocolPartListDateFieldValidSince',
											disabled: data.protocolList.length === 0,
											bind: {
												value: '{reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.protocolValidSince.name + '}',
												maxValue: '{reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.protocolValidUntil.name + '}'
											},
											listeners: {
												change: 'onProtocolPartDateChange'
											},
											flex: 1
										},
										{
											xtype: 'box',
											html: '-',
											padding: '5 10 0 0'

										},
										{
											xtype: 'bcDateField',
											metadata: PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.protocolValidUntil,
											reference: 'protocolPartListDateFieldValidUntil',
											disabled: data.protocolList.length === 0,
											bind: {
												value: '{reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.protocolValidUntil.name + '}',
												minValue: '{reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.protocolValidSince.name + '}'
											},
											listeners: {
												change: 'onProtocolPartDateChange'
											},
											flex: 1
										}
									]
								},
								{
									xtype: 'bcKeyValueCombo',
									fieldLabel: PSAFS.i18n.text.view.customer.report.CustomerReportDialog.filter.PROTOCOLTYPE,
									metadata: PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.protocolType,
									bind: {
										value: '{reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.protocolType.name + '}',
									},
									listeners: {
										select: 'onProtocolPartDateChange'
									},
									disabled: data.protocolList.length === 0,
									forceSelection: true,
									searchSupport: true,
									minChars: 3,
									width: this.WIDTH.protocoltype,
									labelAlign: 'top',
									store: {
										type: 'bcKeyValueStore',
										url: 'customer/readAvailableProtocolTypeReportList.json',
										proxy: {
											extraParams: {
												customerId: data.customerId,
												customerReportType: BC.utils.RecordUtils.idOf(data.customerReportType)
											}
										}
									}
								},
								{
									xtype: 'bcCheckBox',
									fieldLabel: PSAFS.i18n.text.view.customer.report.CustomerReportDialog.filter.PROTOCOLVALIDITYPERIODFILTERUSEDFORCARMODELS,
									metadata: PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.protocolValidityPeriodFilterUsedForCarModels,
									bind: {
										value: '{reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.protocolValidityPeriodFilterUsedForCarModels.name + '}',
									},
									disabled: data.protocolList.length === 0,
									labelAlign: 'top'
								},
								{
									xtype: 'box',
									html: PSAFS.i18n.text.customer.reportDialog.column.PRINTED,
									style: 'font-weight: bold',
									padding: '5 0 0 168',
									width: 220
								}
							]
						}
					]
				};
				newItems.push(newItem);

				let protocolListContainer = {
					xtype: 'checkboxgroup',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					metadata: PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.protocolList,
					padding: '0 0 0 16',
					defaults: {
						padding: '0 4 0 0'
					},
					reference: 'protocolListContainer',
				};
				me.generateProtocolListItems(data.protocolList, protocolListContainer);
				newItems.push(protocolListContainer);
			} else if (item.id === PSAFS.EnumMetadata.customer.CustomerReportPart.constants.BONUS.name) {
				let newItem = {
					xtype: 'container',
					layout: 'hbox',
					defaults: {
						padding: '0 10 0 0'
					},
					items: [
						{
							xtype: 'checkbox',
							boxLabel: item.text,
							name: item.id,
							checked: data.bonusList.length > 0,
							listeners: {
								change: 'onBonusPartListCheckboxChange'
							}
						},
						{
							xtype: 'bcDateField',
							metadata: PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.bonusValidSince,
							reference: 'bonusPartListDateFieldValidSince',
							disabled: data.bonusList.length === 0,
							bind: {
								value: '{reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.bonusValidSince.name + '}',
								maxValue: '{reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.bonusValidUntil.name + '}'
							},
							listeners: {
								change: 'onBonusPartDateChange'
							}
						},
						{
							xtype: 'box',
							html: '-',
							padding: '5 10 0 0'

						},
						{
							xtype: 'bcDateField',
							metadata: PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.bonusValidUntil,
							reference: 'bonusPartListDateFieldValidUntil',
							disabled: data.bonusList.length === 0,
							bind: {
								value: '{reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.bonusValidUntil.name + '}',
								minValue: '{reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.bonusValidSince.name + '}'
							},
							listeners: {
								change: 'onBonusPartDateChange'
							}
						},
						{
							xtype: 'box',
							html: PSAFS.i18n.text.customer.reportDialog.column.PRINTED,
							style: 'font-weight: bold',
							padding: '5 0 0 88',
						},
					]
				};
				newItems.push(newItem);
				let bonusListContainer = {
					xtype: 'checkboxgroup',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					metadata: PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.bonusList,
					padding: '0 0 0 10',
					defaults: {
						padding: '0 4 0 0'
					},
					reference: 'bonusListContainer',
				};
				me.generateBonusListItems(data.bonusList, bonusListContainer);
				newItems.push(bonusListContainer);
			} else if (item.id === PSAFS.EnumMetadata.customer.CustomerReportPart.constants.CUSTOMER_BASE.name) {

				let newItem = {
					boxLabel: item.text,
					name: item.id,
					checked: isPartSelected(item),
					listeners: {
						change: 'onPartListCheckboxChange'
					}
				};
				newItems.push(newItem);

			} else if (item.id === PSAFS.EnumMetadata.customer.CustomerReportPart.constants.CUSTOMER_SUBSIDIARY.name) {
				let newItem = {
					boxLabel: item.text,
					name: item.id,
					checked: isPartSelected(item),
					listeners: {
						change: 'onPartListCheckboxChange'
					}
				};
				newItems.push(newItem);

			} else {
				let newItem = {
					boxLabel: item.text,
					name: item.id,
					listeners: {
						change: 'onPartListCheckboxChange'
					}
				};
				newItems.push(newItem);
			}
		});

		checkboxGroup.add(newItems);
		let createPdfBtnDisabled = true,
			noListItemChecked = false;
		if (data.customerSubsidiaryListIncluded) {
			createPdfBtnDisabled = false;
		}
		if (data.bonusList.length !== 0) {
			createPdfBtnDisabled = true;
			noListItemChecked = true;
			data.bonusList.forEach((item) => {
				if (item.selected) {
					createPdfBtnDisabled = false;
					noListItemChecked = false;
					return false;
				}
			})
		}
		if (data.protocolList.length !== 0 && !noListItemChecked) {
			createPdfBtnDisabled = true;
			data.protocolList.forEach((item) => {
				if (item.selected) {
					createPdfBtnDisabled = false;
					return false;
				}
			})
		}

		vm.set('createPdfBtnDisabled', createPdfBtnDisabled);
	},

	generateBonusListItems: function (bonusList, container = null) {
		let bonusListContainer = this.lookupReference('bonusListContainer'),
			me = this,
			vm = me.getViewModel(),
			bonusListItems = [];
		vm.set('reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.bonusList.name, bonusList);
		bonusList.forEach(
			/**
			 *
			 * @param {PSAFS.bonus.report.BonusReportInfoItemOTO} item
			 */
			(item) => {
				let bonusReportStateStyle = 'color:';
				switch (item.bonusReportState.id) {
					case PSAFS.EnumMetadata.bonus.report.BonusReportState.constants.GENERATED.name:
						bonusReportStateStyle += 'green';
						break;
					case PSAFS.EnumMetadata.bonus.report.BonusReportState.constants.NOT_GENERATED.name:
						bonusReportStateStyle += 'red';
						break;
					case PSAFS.EnumMetadata.bonus.report.BonusReportState.constants.OUTDATED.name:
						bonusReportStateStyle += '#ffc935';
				}

				let bonusStateStyle = 'color:';
				let applyValidPeriodStyle = false;
				switch (item.bonusStateColor) {
					case PSAFS.EnumMetadata.bonus.report.BonusReportBonusStateColor.constants.GREEN.name:
						bonusStateStyle += 'green';
						break;
					case PSAFS.EnumMetadata.bonus.report.BonusReportBonusStateColor.constants.RED.name:
						bonusStateStyle += 'red';
						applyValidPeriodStyle = true;
						break;
					case PSAFS.EnumMetadata.bonus.report.BonusReportBonusStateColor.constants.YELLOW.name:
						bonusStateStyle += '#ffc935';
				}

				let newCheckBox = {
					xtype: 'container',
					layout: 'hbox',
					defaults: {
						padding: '4 10 0 0'
					},
					items: [
						{
							xtype: 'checkbox',
							padding: '0 10 0 0',
							boxLabel: item.mandant.text + ": " + item.bonusCode,
							inputValue: item.bonusId,
							name: item.bonusCode,
							defaultBindProperty: null,
							checked: item.selected,
							width: 240,
							listeners: {
								change: 'onBonusListContainerCheckboxChange'
							}
						},
						{
							xtype: 'box',
							html: item.bonusState.text,
							style: bonusStateStyle,
							width: 130
						},
						{
							xtype: 'box',
							html: BC.utils.DateUtils.formatDate(item.validSince, BC.utils.DateUtils.formats.DATE_ONLY) + ' - ' + BC.utils.DateUtils.formatDate(item.validUntil, BC.utils.DateUtils.formats.DATE_ONLY),
							style: applyValidPeriodStyle ? bonusStateStyle : ''
						},
						{
							xtype: 'box',
							style: bonusReportStateStyle,
							html: item.bonusReportState.text,
							margin: '0 20'
						},
					]
				};
				bonusListItems.push(newCheckBox);
			});

		if (Ext.isEmpty(bonusListItems) && !container) {
			bonusListItems.push({
				xtype: 'box',
				style: 'color: red',
				margin: '0 0 10 20',
				html: PSAFS.i18n.text.view.customer.report.CustomerReportDialog.NO_BONUSES
			});
		}

		if (container) {
			container.items = bonusListItems;
		} else {
			bonusListContainer.removeAll();
			bonusListContainer.add(bonusListItems);
		}
	},

	generateProtocolListItems: function (protocolList, container = null) {
		let protocolListContainer = this.lookupReference('protocolListContainer'),
			me = this,
			vm = me.getViewModel(),
			protocolListItems = [];
		vm.set('reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.protocolList.name, protocolList);
		protocolList.forEach(
			/**
			 *
			 * @param {PSAFS.protocol.report.ProtocolReportInfoItemOTO} item
			 */
			(item) => {
				let protocolReportStateStyle = 'color:';
				switch (item.protocolReportState.id) {
					case PSAFS.EnumMetadata.protocol.report.ProtocolReportState.constants.GENERATED.name:
						protocolReportStateStyle += 'green';
						break;
					case PSAFS.EnumMetadata.protocol.report.ProtocolReportState.constants.NOT_GENERATED.name:
						protocolReportStateStyle += 'red';
						break;
					case PSAFS.EnumMetadata.protocol.report.ProtocolReportState.constants.OUTDATED.name:
						protocolReportStateStyle += '#ffc935';
				}

				let protocolStateStyle = 'color:';
				let applyValidPeriodStyle = false;
				switch (item.protocolStateColor) {
					case PSAFS.EnumMetadata.protocol.report.ProtocolReportProtocolStateColor.constants.GREEN.name:
						protocolStateStyle += 'green';
						break;
					case PSAFS.EnumMetadata.protocol.report.ProtocolReportProtocolStateColor.constants.RED.name:
						protocolStateStyle += 'red';
						applyValidPeriodStyle = true;
						break;
					case PSAFS.EnumMetadata.protocol.report.ProtocolReportProtocolStateColor.constants.YELLOW.name:
						protocolStateStyle += '#ffc935';
				}

				let newCheckBox = {
					xtype: 'container',
					layout: 'hbox',
					defaults: {
						padding: '4 10 0 12'
					},
					items: [
						{
							xtype: 'checkbox',
							padding: '0 10 0 0',
							boxLabel: item.mandant.text + ": " + item.protocolCode,
							inputValue: item.protocolId,
							name: item.protocolCode,
							defaultBindProperty: null,
							checked: item.selected,
							width: this.WIDTH.protocol,
							listeners: {
								change: 'onProtocolListContainerCheckboxChange'
							}
						},
						{
							xtype: 'box',
							html: item.protocolTypeName,
							width: this.WIDTH.protocoltype + 12,
						},
						{
							xtype: 'box',
							html: item.protocolState.text,
							style: protocolStateStyle,
							width: 130
						},
						{
							xtype: 'box',
							html: BC.utils.DateUtils.formatDate(item.validSince, BC.utils.DateUtils.formats.DATE_ONLY) + ' - ' + BC.utils.DateUtils.formatDate(item.validUntil, BC.utils.DateUtils.formats.DATE_ONLY),
							style: applyValidPeriodStyle ? protocolStateStyle : ''
						},
						{
							xtype: 'box',
							style: protocolReportStateStyle,
							html: item.protocolReportState.text,
							margin: '0 20'
						},
					]
				};
				protocolListItems.push(newCheckBox);
			});
		if (Ext.isEmpty(protocolListItems) && !container) {
			protocolListItems.push({
				xtype: 'box',
				style: 'color: red',
				margin: '0 0 10 20',
				html: PSAFS.i18n.text.view.customer.report.CustomerReportDialog.NO_PROTOCOLS
			});
		}

		if (container) {
			container.items = protocolListItems;
		} else {
			protocolListContainer.removeAll();
			protocolListContainer.add(protocolListItems);
		}
	},

	onPartListCheckboxChange: function () {
		let me = this,
			vm = this.getViewModel(),
			partList = vm.get('reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.availableCustomerReportPartList.name),
			checkboxGroupValues = this.lookupReference('reportPartListCheckBoxGroup').getValue();

		let anyCheckboxGroupSet = false,
			anyCheckboxGroupSetExceptCustomerSubsidiary = false,
			allCheckboxGroupSetValid = true,
			otherPartSelected = false;
		partList.forEach((item) => {
			if (checkboxGroupValues.hasOwnProperty(item.id)) {
				anyCheckboxGroupSet = true;
				if (item.id !== PSAFS.EnumMetadata.customer.CustomerReportPart.constants.CUSTOMER_SUBSIDIARY.name) {
					anyCheckboxGroupSetExceptCustomerSubsidiary = true;
				}
				if (item.id === PSAFS.EnumMetadata.customer.CustomerReportPart.constants.PROTOCOL.name) {
					if (Object.keys(me.lookupReference('protocolListContainer').getValue()).length === 0) {
						allCheckboxGroupSetValid = false;
					}
				} else if (item.id === PSAFS.EnumMetadata.customer.CustomerReportPart.constants.BONUS.name) {
					if (Object.keys(me.lookupReference('bonusListContainer').getValue()).length === 0) {
						allCheckboxGroupSetValid = false;
					}
				} else {
					otherPartSelected = true;
				}
			}
		});

		(vm.get('customerReportType') === PSAFS.EnumMetadata.customer.CustomerReportType.constants.CUSTOMER_LEASER.name)
			? vm.set('createPdfBtnDisabled', !anyCheckboxGroupSetExceptCustomerSubsidiary || !allCheckboxGroupSetValid)
			: vm.set('createPdfBtnDisabled', !anyCheckboxGroupSet || !allCheckboxGroupSetValid);

		vm.set('createLeaserFileDisabled', !anyCheckboxGroupSet || !allCheckboxGroupSetValid || otherPartSelected);
		const customerReportPartList = this.createCustomerReportPartList(vm);
		vm.set('customerReportPartList', customerReportPartList);
		vm.notify();
		this.validateCustomerReport(customerReportPartList);
	},

	validateCustomerReport: function (customerReportPartList) {
		const me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			params = {
				customerId: vm.get('customerId'),
				customerReportType: vm.get('customerReportType'),
				customerReportPartList: customerReportPartList,
				languageId: BC.utils.RecordUtils.idOf(vm.get('reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.language.name))
			};

		dlg.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'customer/validateCustomerReport.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type {PSAFS.customer.CustomerReportValidationResultOTO} data */
				const data = result.data;

				if (result.success && data) {

					me.getStore('languageListStore').loadRawData(data.availableLanguageList);
					vm.set('reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.language.name, data.language);
				}

			})
			.always(dlg.setLoading.bind(dlg, false))
			.done();

	},

	onProtocolListContainerCheckboxChange: function (cmp) {
		let me = this,
			vm = me.getViewModel(),
			protocolList = vm.get('reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.protocolList.name),
			mainCheckbox = Ext.ComponentQuery.query('checkbox[name=' + PSAFS.EnumMetadata.customer.CustomerReportPart.constants.PROTOCOL.name + ']')[0],
			checkboxGroupValues = me.lookupReference('reportPartListCheckBoxGroup').getValue();
		if (cmp.hasFocus) {
			let numberOfProtocolCheckboxesSet = 0;
			protocolList.every((item) => {
				if (checkboxGroupValues.hasOwnProperty(item[PSAFS.modelGen.protocol.report.ProtocolReportInfoItemOTOModel.metadata.protocolCode.name])) {
					numberOfProtocolCheckboxesSet++;
				}
				return true;
			});
			if (numberOfProtocolCheckboxesSet === 0) {
				mainCheckbox.removeCls(mainCheckbox.checkedCls + '-minus');
				mainCheckbox.setValue(false);
			} else if (numberOfProtocolCheckboxesSet === vm.get('reportData.protocolList').length) {
				mainCheckbox.removeCls(mainCheckbox.checkedCls + '-minus');
				mainCheckbox.setValue(true);
			} else {
				mainCheckbox.addCls(mainCheckbox.checkedCls + '-minus');
				mainCheckbox.setValue(true);
			}
			me.onPartListCheckboxChange();
		}
	},

	onBonusListContainerCheckboxChange: function (cmp) {
		let me = this,
			vm = me.getViewModel(),
			bonusList = vm.get('reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.bonusList.name),
			mainCheckbox = Ext.ComponentQuery.query('checkbox[name=' + PSAFS.EnumMetadata.customer.CustomerReportPart.constants.BONUS.name + ']')[0],
			checkboxGroupValues = me.lookupReference('reportPartListCheckBoxGroup').getValue();
		if (cmp.hasFocus) {
			let numberOfBonusCheckboxesSet = 0;
			bonusList.every((item) => {
				if (checkboxGroupValues.hasOwnProperty(item[PSAFS.modelGen.bonus.report.BonusReportInfoItemOTOModel.metadata.bonusCode.name])) {
					numberOfBonusCheckboxesSet++;
				}
				return true;
			});
			if (numberOfBonusCheckboxesSet === 0) {
				mainCheckbox.removeCls(mainCheckbox.checkedCls + '-minus');
				mainCheckbox.setValue(false);
			} else if (numberOfBonusCheckboxesSet === vm.get('reportData.bonusList').length) {
				mainCheckbox.removeCls(mainCheckbox.checkedCls + '-minus');
				mainCheckbox.setValue(true);
			} else {
				mainCheckbox.addCls(mainCheckbox.checkedCls + '-minus');
				mainCheckbox.setValue(true);
			}
			me.onPartListCheckboxChange();
		}
	},

	onProtocolPartListCheckboxChange: function (cmp, value) {
		let me = this,
			protocolList = me.lookupReference('protocolListContainer'),
			v = this.getView();

		protocolList.setVisible(value);
		me.lookupReference('protocolPartListDateFieldValidSince').setDisabled(!value);
		me.lookupReference('protocolPartListDateFieldValidUntil').setDisabled(!value);
		v.down('combobox[name=' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.protocolType.name + ']').setDisabled(!value);
		v.down('checkbox[name=' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.protocolValidityPeriodFilterUsedForCarModels.name + ']').setDisabled(!value);
		if (cmp.hasFocus) {
			cmp.removeCls(cmp.checkedCls + '-minus');
			if (value) {
				let checkboxItems = me.lookupReference('protocolListContainer').query('checkbox');
				checkboxItems.forEach((checkbox) => {
					checkbox.setValue(true);
				});
			}
		}
		me.onPartListCheckboxChange();
	},

	onBonusPartListCheckboxChange: function (cmp, value) {
		let me = this,
			bonusList = me.lookupReference('bonusListContainer'),
			bonusPartListDateFieldValidSince = me.lookupReference('bonusPartListDateFieldValidSince'),
			bonusPartListDateFieldValidUntil = me.lookupReference('bonusPartListDateFieldValidUntil');
		bonusList.setVisible(value);
		bonusPartListDateFieldValidSince.setDisabled(!value);
		bonusPartListDateFieldValidUntil.setDisabled(!value);
		if (cmp.hasFocus) {
			cmp.removeCls(cmp.checkedCls + '-minus');
			let checkboxItems = me.lookupReference('bonusListContainer').query('checkbox');
			checkboxItems.forEach((checkbox) => {
				checkbox.setValue(value);
			});
		}
		me.onPartListCheckboxChange();
	},

	getSelectedProtocolIdList: function () {
		let me = this,
			vm = me.getViewModel(),
			protocolListSelected = me.lookupReference('protocolListContainer').getValue(),
			protocolList = vm.get('reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.protocolList.name);
		let selectedItems = [];
		protocolList.forEach((item) => {
			if (protocolListSelected.hasOwnProperty(item.protocolCode)) {
				selectedItems.push(protocolListSelected[item.protocolCode]);
			}
		});
		return selectedItems;
	},

	getSelectedBonusIdList: function () {
		let me = this,
			vm = me.getViewModel(),
			bonusListContainer = me.lookupReference('bonusListContainer'),
			bonusListSelected = bonusListContainer ? bonusListContainer.getValue() : {},
			bonusList = vm.get('reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.bonusList.name);
		let selectedItems = [];
		bonusList.forEach((item) => {
			if (bonusListSelected.hasOwnProperty(item.bonusCode)) {
				selectedItems.push(bonusListSelected[item.bonusCode]);
			}
		});
		return selectedItems;
	},

	onProtocolPartDateChange: function (cmp, value) {
		if (!this.lookupReference('protocolListContainer').isVisible() || !(cmp.hasFocus || cmp.getPicker().hasFocus)) {
			return;
		}
		this.getViewModel().notify();
		const protocolValidSinceField = this.lookupReference('protocolPartListDateFieldValidSince'),
			protocolValidUntil = this.lookupReference('protocolPartListDateFieldValidUntil');
		if (protocolValidSinceField.isValid() && protocolValidUntil.isValid()) {
			const me = this,
				v = me.getView(),
				vm = me.getViewModel(),
				leaserCustomerId = BC.utils.RecordUtils.idOf(vm.get('leaserLegalNameDialogSelect')),
				params = {
					customerId: vm.get('customerId'),
					customerReportType: vm.get('customerReportType'),
					leaserCustomerId: leaserCustomerId,
					validSince: cmp.name === PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.protocolValidSince.name ? value : vm.get('reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.protocolValidSince.name + ''),
					validUntil: cmp.name === PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.protocolValidUntil.name ? value : vm.get('reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.protocolValidUntil.name + ''),
					selectedProtocolIdList: me.getSelectedProtocolIdList(),
					protocolTypeId: BC.utils.RecordUtils.idOf((cmp.name === PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.protocolType.name) ? value : vm.get('reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.protocolType.name))
				};
			v.setLoading(true);

			BC.utils.RequestUtils
				.ajax({
					url: 'customer/readAvailableProtocolReportInfoList.json',
					tContext: vm.get('tContext'),
					params: BC.utils.RequestUtils.encodeRequestParams(params),
				})
				.then(function (result) {
					if (result.success) {
						me.generateProtocolListItems(result.data);
						me.onProtocolListContainerCheckboxChange(cmp);
						me.lookupReference('protocolListContainer').setVisible(true);
					}
				}).always(v.setLoading.bind(v, false))
				.done();
		}
	},

	onBonusPartDateChange: function (cmp, value) {
		if (!this.lookupReference('bonusListContainer').isVisible() || !(cmp.hasFocus || cmp.getPicker().hasFocus)) {
			return;
		}
		const bonusValidSinceField = this.lookupReference('bonusPartListDateFieldValidSince'),
			bonusValidUntil = this.lookupReference('bonusPartListDateFieldValidUntil');
		if (bonusValidSinceField.isValid() && bonusValidUntil.isValid()) {
			const me = this,
				v = me.getView(),
				vm = me.getViewModel(),
				params = {
					customerId: vm.get('customerId'),
					validSince: cmp.name === PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.bonusValidSince.name ? value : vm.get('reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.bonusValidSince.name + ''),
					validUntil: cmp.name === PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.bonusValidUntil.name ? value : vm.get('reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.bonusValidUntil.name + ''),
					selectedBonusIdList: me.getSelectedBonusIdList()
				};
			v.setLoading(true);

			BC.utils.RequestUtils
				.ajax({
					url: 'customer/readAvailableBonusReportInfoList.json',
					tContext: vm.get('tContext'),
					params: BC.utils.RequestUtils.encodeRequestParams(params),
				})
				.then(function (result) {
					if (result.success) {
						me.generateBonusListItems(result.data);
						me.onBonusListContainerCheckboxChange(cmp);
						me.lookupReference('bonusListContainer').setVisible(true);
					}
				}).always(v.setLoading.bind(v, false))
				.done();
		}
	},

	onCreatePdf: function () {
		const me = this,
			v = me.getView(),
			reportData = { customerReportITO: me.createCustomerReportITO() },
			params = BC.utils.RequestUtils.encodeRequestParams(reportData);

		if (!v.down('form').isValid()) {
			return;
		}

		BC.utils.ResourceUtils.generateAndDownloadFile({
			refreshType: 'wait',
			requestConfig: {
				url: 'customer/readReportExport.json',
				params: params,
			},
			finishCallbackFn: function () {
				v.setLoading(false);
				me.onCancel();
			}
		}, true);
	},

	onCreateDownload: function () {
		const me = this,
			v = me.getView(),
			reportData = { customerReportITO: me.createCustomerReportITO() },
			params = BC.utils.RequestUtils.encodeRequestParams(reportData);

		if (!v.down('form').isValid()) {
			return;
		}

		BC.utils.ResourceUtils.generateAndDownloadFile({
			refreshType: 'wait',
			requestConfig: {
				url: 'customer/readCustomerLeaserProtocolCarModelVersionReport.json',
				params: params,
			},
			finishCallbackFn: function () {
				v.setLoading(false);
				me.onCancel();
			}
		}, true);
	},

	/**
	 * @return {PSAFS.modelGen.customer.report.CustomerReportITOModel}
	 */
	createCustomerReportITO: function () {
		let me = this,
			vm = me.getViewModel(),
			newCustomerReportITO = BC.utils.RecordUtils.getByTOMetadata(vm.get('reportData'), PSAFS.modelGen.customer.report.CustomerReportITOModel.metadata);

		newCustomerReportITO.customerId = vm.get('customerId');
		newCustomerReportITO.customerLeaserId = BC.utils.RecordUtils.idOf(vm.get('leaserLegalNameDialogSelect'));
		newCustomerReportITO.customerReportPartList = this.createCustomerReportPartList(vm);
		newCustomerReportITO.protocolValidSince = newCustomerReportITO.protocolValidSince ? BC.utils.DateUtils.formatDate(newCustomerReportITO.protocolValidSince, BC.utils.DateUtils.formats.SERVER) : newCustomerReportITO.protocolValidSince;
		newCustomerReportITO.protocolValidUntil = newCustomerReportITO.protocolValidUntil ? BC.utils.DateUtils.formatDate(newCustomerReportITO.protocolValidUntil, BC.utils.DateUtils.formats.SERVER) : newCustomerReportITO.protocolValidUntil;
		newCustomerReportITO.bonusValidSince = newCustomerReportITO.bonusValidSince ? BC.utils.DateUtils.formatDate(newCustomerReportITO.bonusValidSince, BC.utils.DateUtils.formats.SERVER) : newCustomerReportITO.bonusValidSince;
		newCustomerReportITO.bonusValidUntil = newCustomerReportITO.bonusValidUntil ? BC.utils.DateUtils.formatDate(newCustomerReportITO.bonusValidUntil, BC.utils.DateUtils.formats.SERVER) : newCustomerReportITO.bonusValidUntil;
		newCustomerReportITO.protocolList = me.getSelectedProtocolIdList();
		newCustomerReportITO.bonusList = me.getSelectedBonusIdList();
		return newCustomerReportITO;
	},

	createCustomerReportPartList: function (vm) {
		const customerReportPartList = [],
			availableCustomerReportPartList = vm.get('reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.availableCustomerReportPartList.name),
			checkboxGroup = this.lookupReference('reportPartListCheckBoxGroup'),
			checked = checkboxGroup.getValue();
		availableCustomerReportPartList.forEach((item) => {
			if (checked.hasOwnProperty(item.id)) {
				customerReportPartList.push(item.id);
			}
		});

		return Ext.isEmpty(customerReportPartList)
			? null
			: customerReportPartList;
	},

	/**
	 * @private
	 * @param {PSAFS.customer.report.CustomerReportDetailOTO} data
	 */
	fixDateFields: function (data) {
		try {
			if (Ext.isString(data.protocolValidSince)) {
				data.protocolValidSince = Ext.Date.parse(data.protocolValidSince, BC.utils.DateUtils.formats.SERVER)
			}
			if (Ext.isString(data.protocolValidUntil)) {
				data.protocolValidUntil = Ext.Date.parse(data.protocolValidUntil, BC.utils.DateUtils.formats.SERVER)
			}

		} catch (error) {
		}
	},

	onCancel: function () {
		let me = this,
			v = me.getView();
		v.hide();
		v.destroy();
	},

	onReportDocumentClick: function (cmp, record) {
		BC.utils.ResourceUtils.downloadFile('system/readDocument.downmedia', { docId: record.data.documentId }, true);
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} response - response data
	 */
	onLanguageListStoreResponsedata: function (store, response) {
		const vm = this.getViewModel(),
			reportData_language = 'reportData.' + PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.language.name;
		if (response.data) {
			if (response.data.length === 0) {
				vm.set('reportData_language', null);
			} else if (response.data.length === 1) {
				vm.set('reportData_language', response.data[0]);
			} else {
				const currentLanguageId = BC.utils.RecordUtils.idOf(vm.get(reportData_language));
				let isLanguageStillValid = false;
				if (currentLanguageId) {
					response.data.forEach((item) => {
						if (item.id === currentLanguageId) {
							isLanguageStillValid = true;
						}
					});
					if (!isLanguageStillValid) {
						vm.set('reportData_language', null);
					}
				}
			}


		}
	}

});