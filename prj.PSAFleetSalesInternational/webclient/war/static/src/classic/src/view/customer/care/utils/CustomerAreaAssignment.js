/**
 * Customer Area Assignment
 *
 * @author simon.kohout
 * @since 25.05.2021
 */
Ext.define('PSAFS.view.customer.care.utils.CustomerAreaAssignment', {
	extend: 'Ext.Container',
	alias: 'widget.psafsCustomerAreaAssignment',

	requires: [
		'BC.ToMetadata',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.RadioGroup',
		'BC.component.grid.GridPanel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.form.FieldSet',
		'Ext.grid.column.Action',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.component.form.FormDisplayField',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerAreaAssigmentOTOModel',
		'PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel',
		'PSAFS.view.customer.care.utils.CustomerAreaAssignmentController',
		'PSAFS.view.customer.care.utils.CustomerAreaAssignmentViewModel',
		'PSAFS.view.customer.care.utils.CustomerSalesAreaDialog'
	],


	config: {
		/**
		 * @cfg (PSAFS.customer.CustomerAreaAssigmentOTO} customerAreaAssigmentData) data which are loaded into the form
		 */
		customerAreaAssigmentData: null,
		customerId: null,
		customerCareType: null,
		internationalCustomer: null,
		parentCmpMode: null
	},

	updateCustomerAreaAssigmentData: function (customerAreaAssigmentData) {
		const vm = this.getViewModel(),
			metadata = PSAFS.modelGen.customer.CustomerAreaAssigmentOTOModel.metadata;

		vm.set('customerAreaAssigmentData', customerAreaAssigmentData);
		vm.getStore('salesAreaStore').loadRawData(customerAreaAssigmentData.customerSalesAreaList);

		vm.set(metadata.customerCareKamDistrictFieldsPermissionLevel.name, customerAreaAssigmentData.customerCareKamDistrictFieldsPermissionLevel);
		vm.set(metadata.customerCareSalesAreaFieldsPermissionLevel.name, customerAreaAssigmentData.customerCareSalesAreaFieldsPermissionLevel);
		vm.set(metadata.kamDistrictSelectionPermissionLevel.name, customerAreaAssigmentData.kamDistrictSelectionPermissionLevel);
		vm.set(metadata.preferredKamDistrictSelectionPermissionLevel.name, customerAreaAssigmentData.preferredKamDistrictSelectionPermissionLevel);
		vm.set(metadata.kamDistrictGenerationReportPermissionLevel.name, customerAreaAssigmentData.kamDistrictGenerationReportPermissionLevel);

	},

	updateCustomerId: function (customerId) {
		this.getViewModel().set('customerId', customerId);
	},

	updateCustomerCareType: function (customerCareType) {
		this.getViewModel().set('customerCareType', customerCareType);
	},

	updateInternationalCustomer: function (internationalCustomer) {
		this.getViewModel().set('internationalCustomer', internationalCustomer);
	},


	updateParentCmpMode: function (parentCmpMode) {
		this.getViewModel().set('parentCmpMode', parentCmpMode);
	},

	controller: 'psafsCustomerAreaAssignmentController',
	viewModel: {
		type: 'psafsCustomerAreaAssignment'
	},


	dialogParentResolver: null,

	_salesAreaModificationDialog: null,

	getSalesAreaModificationDialog: function () {
		var me = this,
			dlg = me._salesAreaModificationDialog;

		if (dlg != null && !dlg.destroyed && !dlg.destroying) {
			return dlg;
		}

		var parent = Ext.isFunction(me.dialogParentResolver) ? me.dialogParentResolver() : me;
		dlg = parent.add({
			xtype: 'psafsCustomerSalesAreaDialog',
			listeners: {
				datachanged: function (arg) {
					me.lookupController().onSalesAreaModification(arg);
				}
			}
		});
		me._salesAreaModificationDialog = dlg;
		return dlg;
	},

	layout: {
		type: 'vbox',
		align: 'stretch'
	},
	scrollable: true,

	items: [
		{
			xtype: 'fieldset',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			maxWidth: 440,
			defaults: {
				labelWidth: 120
			},
			maxHeight: 230,
			hidden: true,
			//margin: '0 0 0 0',
			title: '</strong>' + PSAFS.i18n.text.customer.care.title.OWNERSHIP + '</strong>',
			bind: {
				hidden: '{kamFieldsHidden}'
			},
			items: [
				{
					xtype: 'button',
					text: PSAFS.i18n.text.dealer.care.btn.label.GENERATEKAMSALESREPORT,
					highlight: true,
					iconCls: 'icon-pdf14',
					handler: 'onGenerateKAMSalesReport',
					bind: {
						behavior: '{kamDistrictGenerationReportBehavior}'
					}
				},
				{
					xtype: 'container',
					layout: {
						type: 'hbox',
						align: 'stretch'
					},
					height: 55,
					margin: '10 0 6 0',
					items: [
						{
							xtype: 'bcRadioGroup',
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
							metadata: PSAFS.modelGen.customer.CustomerAreaAssigmentOTOModel.metadata.kamDistrictAssigmentType,
							dataPropertyName: BC.ToMetadata.KeyValueOTO.fields.id.name,
							defaultBindProperty: null,
							margin: '0 0 15 0',
							columns: 1,
							flex: 1, //width issue fix for IE
							vertical: true,
							anchor: '100%',
							defaults: {
								defaultBindProperty: null,
								height: 15
							},
							listeners: {
								change: 'onKamSalesAreaTypeChange'
							},
							bind: {
								value: '{customerAreaAssigmentData.' + PSAFS.modelGen.customer.CustomerAreaAssigmentOTOModel.metadata.kamDistrictAssigmentType.name + '}'
							},
							items: [
								{
									boxLabel: PSAFS.i18n.text.customer.field.label.KAM_PORTFOLIO,
									inputValue: PSAFS.EnumMetadata.system.KamDistrictAssigmentType.constants.DEFAULT.name,
									margin: '0 0 5 0',
									checked: true,
									bind: {
										hidden: '{!kamDistrictBehavior.visible}'
									}
								},
								{
									boxLabel: PSAFS.i18n.text.customer.field.label.MANUAL_PORTFOLIO_SELECTION,
									inputValue: PSAFS.EnumMetadata.system.KamDistrictAssigmentType.constants.MANUALLY.name,
									bind: {
										hidden: '{!preferredKamSalesAreaBehavior.visible}'
									}
								}
							]
						},
						{
							xtype: 'fieldcontainer',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							width: 75,
							height: 55,
							defaults: {
								width: 75,
								height: 12
							},
							items: [
								{
									xtype: 'psafsFormDisplayField',
									margin: '2 0 10 0',
									style: 'padding-left: 10px;',
									metadata: PSAFS.modelGen.customer.CustomerAreaAssigmentOTOModel.metadata.kamDistrict,
									renderer: 'keyValueRenderer',
									defaultBindProperty: null,
									bind: {
										hidden: '{!kamDistrictBehavior.visible}',
										value: '{customerAreaAssigmentData.' + PSAFS.modelGen.customer.CustomerAreaAssigmentOTOModel.metadata.kamDistrict.name + '}'
									}
								},
								{
									xtype: 'bcKeyValueCombo',
									metadata: PSAFS.modelGen.customer.CustomerAreaAssigmentOTOModel.metadata.preferredKamDistrict,
									modeBehavior: undefined,
									defaultBindProperty: null,
									matchFieldWidth: false,
									allowBlank: false,
									hidden: true,
									disabled: true,
									editable: true,
									forceSelection: true,
									hideTrigger: true,
									queryCaching: false,
									queryParam: 'query',
									minChars: 2,
									validateBlank: true,
									listConfig: {
										width: 150
									},
									tpl: Ext.create('Ext.XTemplate',
										'<tpl for=".">',
										'<div class="x-boundlist-item" style="border-bottom:1px solid #f0f0f0;">',
										'<div>{text} &nbsp; {responsibleUserName}</div>',
										'</div>',
										'</tpl>'
									),
									bind: {
										store: '{kamDistrictAssigmentStore}',
										disabled: '{preferredKamSalesAreaBehavior.disabled}',
										allowBlank: '{preferredKamSalesAreaBehavior.disabled}',
										hidden: '{!preferredKamSalesAreaBehavior.visible}',
										value: '{customerAreaAssigmentData.' + PSAFS.modelGen.customer.CustomerAreaAssigmentOTOModel.metadata.preferredKamDistrict.name + '}'
									},
									listeners: {
										select: 'onPreferredKamSalesAreaSelect'
									}
								}
							]
						}
					]
				},
				{
					xtype: 'psafsFormDisplayField',
					reference: 'kamDisplayField',
					fieldLabel: PSAFS.i18n.text.common.field.label.KEYACCOUNTMANAGER,
					metadata: PSAFS.modelGen.customer.CustomerAreaAssigmentOTOModel.metadata.responsibleKamUserName,
					defaultBindProperty: null,
					bind: {
						fieldLabel: '{kamUserLabel}',
						value: '{customerAreaAssigmentData.' + PSAFS.modelGen.customer.CustomerAreaAssigmentOTOModel.metadata.responsibleKamUserName.name + '}'
					}
				}, {
					xtype: 'bcKeyValueCombo',
					fieldLabel: PSAFS.i18n.text.customer.field.label.PRIORITY,
					metadata: PSAFS.modelGen.customer.CustomerAreaAssigmentOTOModel.metadata.customerClassification,
					defaultBindProperty: null,
					allowBlank: false,
					required: true,
					editable: false,
					forceSelection: true,
					queryParam: 'query',
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
					bind: {
						store: '{customerClassification}',
						allowBlank: '{kamFieldsHidden}',
						value: '{customerAreaAssigmentData.' + PSAFS.modelGen.customer.CustomerAreaAssigmentOTOModel.metadata.customerClassification.name + '}'
					}
				}
			]

		},
		{
			xtype: 'fieldset',
			title: '<strong>' + PSAFS.i18n.text.customer.care.title.OWNERSHIP + '</strong>',
			maxWidth: 750,
			minWidth: 600,
			hidden: true,
			padding: '10',
			bind: {
				hidden: '{salesAreaFieldsHidden}'
			},
			items: [
				{
					xtype: 'bcGridPanel',
					bind: {
						store: '{salesAreaStore}'
					},
					minHeight: 200,
					width: '100%',
					minWidth: 600,
					enableColumnMove: false,
					enableColumnHide: false,
					sortableColumns: false,
					tbar: [
						PSAFS.component.Button.createButtonNew({
							text: undefined,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
							handler: 'createSalesArea',
							tooltip: PSAFS.i18n.text.ADD_OWNER,
						}),
						PSAFS.component.Button.createButtonNew({
							text: PSAFS.i18n.text.customer.care.utils.CustomerAreaAssignment.button.ADD_ALL,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
							handler: 'addAllRemainingDefaultOwners',
							tooltip: PSAFS.i18n.text.customer.care.utils.CustomerAreaAssignment.button.ADD_ALL_TOOLTIP,
						})
					],
					columns: function () {
						var getCol = BC.utils.ClassicGridUtils.getColumnByType,
							metadata = PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel.metadata;

						return [
							getCol({
								text: PSAFS.i18n.text.BRAND,
								metadata: metadata.mandant,
								renderer: 'keyValueRenderer',
								width: 90
							}),
							getCol({
								text: PSAFS.i18n.text.view.customer.care.utils.CustomerAreaAssignment.column.AREA,
								metadata: metadata.text,
								width: 130
							}),
							getCol({
								text: PSAFS.i18n.text.view.customer.care.utils.CustomerAreaAssignment.column.RESPONSIBLEUSERNAME,
								metadata: metadata.responsibleUserName,
								width: 140,
								flex: 1
							}),
							getCol({
								text: PSAFS.i18n.text.customer.field.label.CREATION_MODE,
								metadata: metadata.assigmentType,
								width: 120,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForCreateOnly,
							}),
							getCol({
								text: PSAFS.i18n.text.RESPONSIBLE_SINCE,
								metadata: metadata.responsibleSince,
								width: 130,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForCreateOnly
							}),
							{
								xtype: 'actioncolumn',
								width: 80,
								align: 'center',
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
								items: [{
									handler: 'editSalesArea',
									tooltip: PSAFS.i18n.text.CHANGE_DISTRICT,
									getClass: function (v, meta, rec) {
										if (rec.get(metadata.customerSalesAreaModificationPermissionLevel.name) === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
											return 'bc-button-edit-icon';
										} else {
											return '';
										}
									}
								}, {
									handler: 'removeSalesArea',
									tooltip: PSAFS.i18n.text.CHANGE_DISTRICT,
									getClass: function (v, meta, rec) {
										if (rec.get(metadata.customerSalesAreaDeletionPermissionLevel.name) === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
											return 'bc-button-detailGrid-remove-icon';
										} else {
											return '';
										}
									}
								}]
							}
						];
					}
				}
			]
		}
	],

	getCustomerAssigmentITO: function () {
		return this.getController().createCustomerAssigmentITO();
	},

	doAdditionalValidation: function () {
		return this.getController().doAdditionalValidation();
	},
});