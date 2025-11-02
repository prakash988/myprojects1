/**
 * transport Planning Parameter Detail Dialog
 *
 * @author Vivek.gn
 * @since 21-06-2021
 */
Ext.define('SDBP.view.admin.parameter.transport.detail.TransportPlanningParameterDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.sdbpTransportPlanningParameterDetailDialog',

	mixins: [SDBP.component.admin.parameter.ProcessResponsePlanningParameterMixin],

	requires: [
		'BC.component.Button',
		'BC.component.form.CheckBox',
		'BC.component.form.DateField',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.NumberField',
		'BC.component.multiselector.MultiSelector',
		'BC.modelGen.KeyValueOTOModel',
		'BC.utils.BehaviorUtils',
		'Ext.form.FieldContainer',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'SDBP.EnumMetadata',
		'SDBP.i18n',
		'SDBP.modelGen.admin.planning.TransportPlanningParameterDetailOTOModel',
		'SDBP.view.admin.parameter.transport.detail.TransportPlanningParameterDetailDialogController',
		'SDBP.view.admin.parameter.transport.detail.TransportPlanningParameterDetailDialogViewModel',
		'SDBP.view.admin.parameter.transport.detail.TransportPlanningParameterHistoryDialog'
	],

	viewModel: { type: 'sdbpTransportPlanningParameterDetailDialogViewModel' },
	controller: 'sdbpTransportPlanningParameterDetailDialogController',

	modeHolder: true,
	bind: {
		mode: '{dialogMode}',
		title: SDBP.i18n.text.view.admin.parameter.transport.detail.TransportPlanningParameterDetailDialog.TITLE + '{transportPlanningParameterDetailData.transportPlanningParameterCode}'
	},

	margin: 0,
	padding: 0,

	width: 560,
	closable: false,
	constrain: true,
	modal: true,

	lazyItems: [{
		xtype: 'sdbpTransportPlanningParameterHistoryDialog',
		lazyConfigName: 'transportPlanningParameterHistoryDialog'
	}],

	planningParameterDefinitionType: SDBP.EnumMetadata.planning.parameter.PlanningParameterDefinitionType.constants.TRANSPORT.name,

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'transportPlanningParameterDetailData',
		markEditableFields: true,
		trackResetOnLoad: false,
		bind: {
			fieldDescriptorList: '{transportPlanningParameterDetailData.fieldDescriptorList}'
		},
		buttons: [
			BC.component.Button.createButtonDelete({
				handler: 'onDelete',
				margin: '0 0 0 5',
				bind: {
					modeBehavior: '{mbBtnDelete}'
				}
			}),
			'->',
			BC.component.Button.createButtonCopy({
				handler: 'onBtnCopy',
				text: SDBP.i18n.text.BASELINEBUDGETBROWSETAB_BTN_COPY_BUDGETRAHMEN_KOPIEREN,
				bind: {
					modeBehavior: '{mbBtnCopy}',
				}
			}),
			BC.component.Button.createButtonDetail({
				handler: 'onHistoryBtnClick',
				iconCls: 'btn-icon-history',
				text: SDBP.i18n.text.view.admin.parameter.transport.detail.TransportPlanningParameterDetailDialog.button.HISTORY,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			}),
			BC.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly

			}),
			BC.component.Button.createButtonCancel({
				handler: 'onEditCancel',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
			}),
			BC.component.Button.createButtonEdit({
				handler: 'onEdit',
				modeBehavior: null,
				bind: {
					modeBehavior: '{mbBtnEdit}',
				}
			}),
			BC.component.Button.createButtonClose({
				handler: 'onCloseDialog',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForEditOnly
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		defaults: {
			labelWidth: 180,
			margin: '0 0 12 0',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		},
		items: [
			{
				xtype: 'fieldcontainer',
				fieldLabel: SDBP.i18n.text.view.admin.parameter.transport.detail.TransportPlanningParameterDetailDialog.fieldset.CAR_LINE_CODE,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
				items: [
					{
						xtype: 'bcMultiSelector',
						fieldName: BC.modelGen.KeyValueOTOModel.metadata.text.name,
						metadata: SDBP.modelGen.admin.planning.TransportPlanningParameterDetailOTOModel.metadata.carModelList,
						bind: {
							store: '{carModelListStore}'
						},
						scrollable: 'y',
						selectToolConfig: BC.component.Button.createButtonChoose({
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
							bind: {
								permissionLevel: '{transportPlanningParameterDetailData.' + SDBP.modelGen.admin.planning.TransportPlanningParameterDetailOTOModel.metadata.carModelListFieldPermissionLevel.name + '}'
							},
							formLine: true,
							handler: function (button) {
								button.up('bcMultiSelector').onShowSearch.call(button.up('bcMultiSelector'));
								button.lookupController().getStore('carModelListSearchStore').reload();
							}
						}),
						search: {
							field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
							bind: {
								store: '{carModelListSearchStore}'
							}
						},
						height: 150
					},
				]
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: SDBP.i18n.text.view.admin.parameter.transport.detail.TransportPlanningParameterDetailDialog.field.TRANSSHIPPOINT,
				metadata: SDBP.modelGen.admin.planning.TransportPlanningParameterDetailOTOModel.metadata.transshipPoint,
				forceSelection: true,
				bind: {
					permissionLevel: '{transportPlanningParameterDetailData.' + SDBP.modelGen.admin.planning.TransportPlanningParameterDetailOTOModel.metadata.transshipPointFieldPermissionLevel.name + '}',
					store: '{transshipPointComboStore}'
				}
			},
			{
				xtype: 'bcNumberField',
				fieldLabel: SDBP.i18n.text.view.admin.parameter.transport.detail.TransportPlanningParameterDetailDialog.field.TRANSITINDAYS,
				metadata: SDBP.modelGen.admin.planning.TransportPlanningParameterDetailOTOModel.metadata.transitInDays
			},
			{
				xtype: 'bcNumberField',
				fieldLabel: SDBP.i18n.text.view.admin.parameter.transport.detail.TransportPlanningParameterDetailDialog.field.TRANSSHIPINDAYS,
				metadata: SDBP.modelGen.admin.planning.TransportPlanningParameterDetailOTOModel.metadata.transshipInDays
			},
			{
				xtype: 'bcNumberField',
				fieldLabel: SDBP.i18n.text.view.admin.parameter.transport.detail.TransportPlanningParameterDetailDialog.field.TRANSITTODEALERINDAYS,
				metadata: SDBP.modelGen.admin.planning.TransportPlanningParameterDetailOTOModel.metadata.transitToDealerInDays
			},
			{
				xtype: 'bcDateField',
				fieldLabel: SDBP.i18n.text.view.admin.parameter.transport.detail.TransportPlanningParameterDetailDialog.field.VALIDSINCE,
				metadata: SDBP.modelGen.admin.planning.TransportPlanningParameterDetailOTOModel.metadata.validSince,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				bind: {
					permissionLevel: '{transportPlanningParameterDetailData.' + SDBP.modelGen.admin.planning.TransportPlanningParameterDetailOTOModel.metadata.validSinceFieldPermissionLevel.name + '}'
				}

			},
			{
				xtype: 'bcDateField',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				fieldLabel: SDBP.i18n.text.view.admin.parameter.transport.detail.TransportPlanningParameterDetailDialog.field.VALIDUNTIL,
				metadata: SDBP.modelGen.admin.planning.TransportPlanningParameterDetailOTOModel.metadata.validUntil,
				bind: {
					minValue: '{transportPlanningParameterDetailData.' + SDBP.modelGen.admin.planning.TransportPlanningParameterDetailOTOModel.metadata.validSince.name + '}',
					permissionLevel: '{transportPlanningParameterDetailData.' + SDBP.modelGen.admin.planning.TransportPlanningParameterDetailOTOModel.metadata.validUntilFieldPermissionLevel.name + '}'
				}
			},
			{
				xtype: 'bcCheckBox',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				fieldLabel: SDBP.i18n.text.view.admin.parameter.transport.detail.TransportPlanningParameterDetailDialog.field.ACTIVE,
				margin: '0 0 0 0',
				metadata: SDBP.modelGen.admin.planning.TransportPlanningParameterDetailOTOModel.metadata.active,
				bind: {
					permissionLevel: '{transportPlanningParameterDetailData.' + SDBP.modelGen.admin.planning.TransportPlanningParameterDetailOTOModel.metadata.activeFieldPermissionLevel.name + '}'
				}
			}
		]
	},

	/**
	 *
	 * @param {String} mode - item of BC.utils.BehaviorUtils.modes
	 * @param {String} [transportPlanningParameterId]
	 */
	initDialog: function (mode, transportPlanningParameterId = null) {
		const vm = this.lookupViewModel();
		vm.set('dialogMode', mode);
		vm.set('transportPlanningParameterId', transportPlanningParameterId);
		this.getController().onRefresh();
		this.show();
	}
});