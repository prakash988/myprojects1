/**
 * Customer Profile Body
 * - included into {@link PSAFS.view.customer.profile.CustomerProfileSubTab} and {@link PSAFS.view.customer.new.NewCustomerProfileStep}
 *
 * @author petr.darbujan
 * @since 05.03.2018
 */
Ext.define('PSAFS.view.customer.profile.CustomerProfileBody', {
	extend: 'PSAFS.component.form.FormPanel',
	alias: 'widget.psafsCustomerProfileBody',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.component.form.NumberField',
		'BC.component.grid.GridPanel',
		'BC.component.grid.plugin.CellEditingPlugin',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.form.FieldContainer',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.component.form.FormDisplayField',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerProfileDataOTOModel',
		'PSAFS.modelGen.customer.fleet.VehicleSegmentItemOTOModel',
		'PSAFS.view.customer.profile.CustomerProfileBodyController',
		'PSAFS.view.customer.profile.CustomerProfileBodyViewModel'
	],

	uses: [
		'PSAFS.view.common.form.GroupedKeyValueComboboxPlugin'
	],

	viewModel: { type: 'psafsCustomerProfileBodyViewModel' },
	controller: /*  */ 'psafsCustomerProfileBodyController',

	listeners: {
		render: function () {
			this.validate();
		}
	},
	markEditableFields: true,
	cls: 'topPaddingZero',
	autoScroll: true,

	bind: {
		fieldDescriptorList: '{fieldDescriptorList}'
	},

	layout: {
		type: 'hbox',
		align: 'stretch'
	},
	items: [
		{
			xtype: 'fieldset',
			width: 450,
			height: 345,
			maxHeight: 365,
			title: '<strong>' + PSAFS.i18n.text.customer.profile.title.CUSTOMERPROFILE + '</strong>',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			defaults: {
				labelWidth: 155,
				margin: '3 0 0 0',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			},
			items: [
				{
					xtype: 'box',
					height: 24,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
					hidden: true,
					bind: {
						html: '{customerProfileChangeInfo}',
						hidden: '{!customerProfileChangeInfo}'
					}
				},
				{
					xtype: 'psafsFormDisplayField',
					fieldLabel: PSAFS.i18n.text.customer.field.label.CONTRACTTYPE,
					metadata: PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.customerContractTypeName,
					bind: {
						value: '{customerProfileData.' + PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.customerContractTypeName.name + '}'
					}
				},
				{
					xtype: 'bcKeyValueCombo',
					fieldLabel: PSAFS.i18n.text.customer.profile.field.label.BRANCH,
					editable: true,
					forceSelection: true,
					hideTrigger: true,
					minChars: 1,
					allowBlank: false,
					hidden: true,
					queryParam: 'likeString',
					plugins: [
						{
							ptype: 'psafsGroupedKeyValueComboboxPlugin'
						}
					],
					metadata: PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.customerBranch,
					bind: {
						store: '{customerBranchStore}',
						value: '{customerProfileData.' + PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.customerBranch.name + '}',
						modeBehavior: '{cBranchComboModeBehavior}'
					}
				},
				{
					xtype: 'bcKeyValueCombo',
					fieldLabel: PSAFS.i18n.text.customer.profile.field.label.BRANCH,
					editable: true,
					forceSelection: true,
					hideTrigger: true,
					minChars: 1,
					allowBlank: false,
					queryParam: 'likeString',
					hidden: true,
					metadata: PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.customerBranch,
					bind: {
						store: '{customerBranchStore}',
						value: '{customerProfileData.' + PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.customerBranch.name + '}',
						modeBehavior: '{pBranchComboModeBehavior}'
					}
				},
				{
					xtype: 'bcNumberField',
					minValue: 0,
					maxWidth: 250,
					fieldLabel: PSAFS.i18n.text.customer.profile.field.label.EMPLOYEECOUNT,
					metadata: PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.employeeCount,
					bind: {
						value: '{customerProfileData.' + PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.employeeCount.name + '}'
					}
				},
				{
					xtype: 'bcNumberField',
					minValue: 0,
					maxWidth: 250,
					fieldLabel: PSAFS.i18n.text.customer.profile.field.label.VEHICLELIFETIME + " "
						+ PSAFS.i18n.text.common.field.label.PRIVATEVEHICLE,
					metadata: PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.privateVehicleLifetime,
					bind: {
						value: '{customerProfileData.' + PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.privateVehicleLifetime.name + '}'
					}
				},
				{
					xtype: 'bcNumberField',
					minValue: 0,
					maxWidth: 250,
					fieldLabel: PSAFS.i18n.text.customer.profile.field.label.ANNUALVEHICLEMILEAGE + " "
						+ PSAFS.i18n.text.common.field.label.PRIVATEVEHICLE,
					metadata: PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.annualPrivateVehicleMileage,
					bind: {
						value: '{customerProfileData.' + PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.annualPrivateVehicleMileage.name + '}'
					}
				},
				{
					xtype: 'bcNumberField',
					minValue: 0,
					maxWidth: 250,
					fieldLabel: PSAFS.i18n.text.customer.profile.field.label.VEHICLELIFETIME + " "
						+ PSAFS.i18n.text.common.field.label.COMMERCIALVEHICLE,
					metadata: PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.commercialVehicleLifetime,
					bind: {
						value: '{customerProfileData.' + PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.commercialVehicleLifetime.name + '}'
					}
				},
				{
					xtype: 'bcNumberField',
					minValue: 0,
					maxWidth: 250,
					fieldLabel: PSAFS.i18n.text.customer.profile.field.label.ANNUALVEHICLEMILEAGE + " "
						+ PSAFS.i18n.text.common.field.label.COMMERCIALVEHICLE,
					metadata: PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.annualCommercialVehicleMileage,
					bind: {
						value: '{customerProfileData.' + PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.annualCommercialVehicleMileage.name + '}'
					}
				},
				{
					xtype: 'bcNumberField',
					minValue: 0,
					maxWidth: 250,
					fieldLabel: PSAFS.i18n.text.customer.field.label.VEHICLEANNUALDEMAND,
					metadata: PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.vehicleAnnualDemand,
					bind: {
						value: '{customerProfileData.' + PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.vehicleAnnualDemand.name + '}'
					}
				},
				{
					xtype: 'bcNumberField',
					minValue: 0,
					maxWidth: 250,
					metadata: PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.vehicleAnnualDemandForMandant,
					bind: {
						value: '{customerProfileData.' + PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.vehicleAnnualDemandForMandant.name + '}',
						fieldLabel: PSAFS.i18n.text.customer.profile.field.label.MANDANTPOTENCIAL
							+ " " + '{userContextLabel}'
					}
				},
				{
					xtype: 'bcKeyValueCombo',
					fieldLabel: PSAFS.i18n.text.customer.profile.field.label.FINACINGTYPE,
					editable: true,
					forceSelection: true,
					metadata: PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.financingType,
					bind: {
						store: '{customerFinancingTypeStore}',
						selection: '{selectedFinancingType}',
						value: '{customerProfileData.' + PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.financingType.name + '}'
					},
					listeners: {
						select: 'onFinancingTypeSelect'
					}
				},
				{
					xtype: 'bcKeyValueCombo',
					fieldLabel: PSAFS.i18n.text.customer.profile.field.label.FINACINGPROVIDER,
					editable: true,
					forceSelection: true,
					metadata: PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.financingProvider,
					bind: {
						store: '{customerFinancingProviderStore}',
						modeBehavior: '{financingProviderModeBehavior}',
						selection: '{selectedFinancingProvider}',
						value: '{customerProfileData.' + PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.financingProvider.name + '}'
					}
				}
			]
		},
		{
			xtype: 'fieldset',
			width: 450,
			height: 345,
			maxHeight: 365,
			title: '<strong>' + PSAFS.i18n.text.customer.profile.title.CUSTOMERVEHICLEPROFILE + '</strong>',
			margin: '0 0 0 20',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			defaults: {
				margin: '0'
			},
			items: [
				{
					xtype: 'box',
					bind: {
						html: '{customerVehicleChangeInfo}'
					}
				},
				{
					xtype: 'bcGridPanel',
					gridConfig: null,
					sortable: false,
					style: 'border: 1px solid #ccccce',
					bind: {
						store: '{vehicleSegmentStore}'
					},
					plugins: [{
						ptype: 'bcCellEditingPlugin',
						clicksToEdit: 1,
						listeners: {
							beforeedit: 'onBeforeCellEdit',
							edit: 'onCellEdit'
						}
					}],
					height: 240,
					margin: '5 0 0 0',
					autoScroll: true,
					columns: function () {

						var getCol = BC.utils.ClassicGridUtils.getColumnByType,
							vehicleSegmentItemOTO = PSAFS.modelGen.customer.fleet.VehicleSegmentItemOTOModel.metadata;

						return [
							getCol({
								text: PSAFS.i18n.text.customer.field.label.SEGMENT,
								metadata: vehicleSegmentItemOTO.vehicleSegmentName,
								tooltip: PSAFS.i18n.text.customer.field.label.SEGMENT,
								cellTooltip: true,
								menuDisabled: true,
								flex: 1
							}),
							getCol({
								text: '<div style="white-space:normal;">' + PSAFS.i18n.text.customer.field.label.TOTALVEHICLECOUNT + '</div>',
								metadata: vehicleSegmentItemOTO.totalVehicleCount,
								showEditIcon: true,
								editor: {
									xtype: 'bcNumberField',
									fieldStyle: 'text-align:center;',
									minValue: 0
								},
								align: 'center',
								summaryType: 'sum',
								menuDisabled: true,
								width: 110,
								renderer: function (value, meta) {   //bcCellEditingPlugin is not adding this class to td, so append class to td.
									meta.tdCls += ' bc-editable-cell';
									return value;
								}
							}),
							getCol({
								metadata: vehicleSegmentItemOTO.mandantVehicleCount,
								menuDisabled: true,
								showEditIcon: true,
								editor: {
									xtype: 'bcNumberField',
									fieldStyle: 'text-align:center;',
									minValue: 0
								},
								bind: {
									text: '<div style="white-space:normal;">' + PSAFS.i18n.text.customer.field.label.MANDANTVEHICLECOUNT
										+ " " + '{userContextLabel}' + '</div>'
								},
								align: 'center',
								summaryType: 'sum',
								width: 110,
								renderer: function (value, meta) {      //bcCellEditingPlugin is not adding this class to td, so append class to td.
									meta.tdCls += ' bc-editable-cell';
									return value;
								}
							})
						]
					}
				},
				{
					xtype: 'fieldcontainer',
					labelWidth: 160,
					fieldLabel: PSAFS.i18n.text.customer.profile.field.label.TOTALVEHICLECOUNT,
					margin: '15 0 0 0',
					layout: 'hbox',
					defaults: {
						width: 124,
						margin: '0 0 0 3',
						fieldStyle: 'text-align:center;'
					},
					items: [
						{
							xtype: 'bcNumberField',
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
							bind: {
								value: '{customerProfileData.totalVehicleCount.totalVehicleCount}'
							},
							validator: function (totalEstimatedVehicleCount) {
								//this.allowBlank = !this.lookupViewModel().get('customerProfileData.vehicleSegmentMandatory');
								var r = (this.lookupController().isDetailedVehicleSegmentValid(totalEstimatedVehicleCount))
									? true
									: PSAFS.i18n.text.customer.profile.msg.INVALIDVEHICLESEGMENT;
								if (r !== true) {
									this.setError(r);
								}
								//this.fireEvent('validitychange', this, r === true);
								return r;
							}
						},
						{
							xtype: 'bcNumberField',
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
							bind: {
								value: '{customerProfileData.totalVehicleCount.mandantVehicleCount}'
							}
						}
					]
				},
				{
					xtype: 'fieldcontainer',
					labelWidth: 160,
					fieldLabel: PSAFS.i18n.text.customer.profile.field.label.ESTIMATEVEHICLECOUNT,
					margin: '3 0 0 0',
					layout: 'hbox',
					defaults: {
						width: 124,
						margin: '0 0 0 3',
						fieldStyle: 'text-align:center;'
					},
					items: [
						{
							xtype: 'bcNumberField',
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
							reference: 'totalEstimatedVehicleCount',
							bindOn: 'both',
							bind: {
								value: '{customerProfileData.estimatedVehicleCount.totalVehicleCount}',
								modeBehavior: '{estimatedTotalCountModeBehavior}'
							},
							validator: function (totalEstimatedVehicleCount) {
								//this.allowBlank = !this.lookupViewModel().get('customerProfileData.vehicleSegmentMandatory');
								var r = (this.lookupController().isVehicleSegmentValid(totalEstimatedVehicleCount))
									? true
									: PSAFS.i18n.text.customer.profile.msg.INVALIDVEHICLESEGMENT;
								if (r !== true) {
									this.markInvalid(r);
								}
								//this.fireEvent('validitychange', this, r === true);
								return r;
							}
						},
						{
							xtype: 'bcNumberField',
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
							bind: {
								value: '{customerProfileData.estimatedVehicleCount.mandantVehicleCount}',
								modeBehavior: '{estimatedMandantCountModeBehavior}'
							}
						}
					]
				}
			]
		}
	],

	/**
	 * @override {@link Ext.form.Panel#isValid()}
	 * @return {boolean}
	 */
	isValid: function () {
		return this.callParent([arguments]) && this.lookupController().isVehicleSegmentValid();
	}
});