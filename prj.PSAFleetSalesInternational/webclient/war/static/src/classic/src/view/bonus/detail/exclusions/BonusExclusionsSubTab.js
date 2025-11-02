/**
 * Bonus Detail Exclusions Sub Tab
 *
 * @author jakub.moravec
 * @since 10-08-2021
 */
Ext.define('PSAFS.view.bonus.detail.exclusions.BonusExclusionsSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsBonusExclusionsSubTab',

	mixins: ['BC.component.tab.mixin.SubTabMixin'],

	requires: [
		'BC.component.form.FormPanel',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.component.bonus.detail.exclusions.BonusExclusionCondition',
		'PSAFS.i18n',
		'PSAFS.view.bonus.detail.exclusions.BonusExclusionsNewDialog',
		'PSAFS.view.bonus.detail.exclusions.BonusExclusionsSubTabController',
		'PSAFS.view.bonus.detail.exclusions.BonusExclusionsSubTabViewModel'
	],

	controller: /* */  'psafsBonusExclusionsSubTabController',
	viewModel: { type: 'psafsBonusExclusionsSubTabViewModel' },

	title: PSAFS.i18n.text.view.bonus.detail.exclusions.BonusDetailExclusionsSubTab.TITLE,

	lazyItems: [
		{ xtype: 'psafsBonusExclusionsNewDialog', lazyConfigName: 'bonusExclusionsNewDialog' },
	],

	modeHolder: true,
	bind: {
		mode: '{subTabMode}'
	},

	tbar: [
		PSAFS.component.Button.createButtonEdit({
			handler: 'onEdit',
			bind: {
				permissionLevel: '{bonusExclusionsData.bonusExclusionsDataModificationPermissionLevel}'
			}
		}),
		PSAFS.component.Button.createButtonSave({
			handler: 'onSave',
			formBind: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		}),
		PSAFS.component.Button.createButtonCancel({
			handler: 'onEditCancel',
			hidden: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		})
	],

	/**
	 * @event datachanged
	 * @param {PSAFS.bonus.base.BonusCreationResultOTO} arg
	 */

	items: [
		{
			xtype: 'bcFormPanel',
			markEditableFields: true,
			layout: {
				type: 'hbox'
			},
			scrollable: true,
			fieldDefaults: {
				labelWidth: 160
			},
			items: [
				{
					xtype: 'container',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					items: [
						{
							xtype: 'psafsBonusExclusionCondition',
							exclusionConditionType: PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.CUSTOMER_SUBSIDIARY.name,
							bind: {
								bonusExclusionCondition: '{bonusExclusionsData.customerSubsidiaryExclusionCondition}'
							},
							bindToRecord: 'bonusExclusionsData'
						},
						{
							xtype: 'psafsBonusExclusionCondition',
							exclusionConditionType: PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.CAR_MODEL.name,
							bind: {
								bonusExclusionCondition: '{bonusExclusionsData.carModelExclusionCondition}'
							},
							bindToRecord: 'bonusExclusionsData'
						},
						{
							xtype: 'psafsBonusExclusionCondition',
							exclusionConditionType: PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.LEASER.name,
							bind: {
								bonusExclusionCondition: '{bonusExclusionsData.leaserExclusionCondition}'
							},
							bindToRecord: 'bonusExclusionsData'
						},
						{
							xtype: 'psafsBonusExclusionCondition',
							exclusionConditionType: PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.CUSTOMER.name,
							bind: {
								bonusExclusionCondition: '{bonusExclusionsData.customerExclusionCondition}'
							},
							bindToRecord: 'bonusExclusionsData'
						}
					]
				},
				{
					xtype: 'psafsBonusExclusionCondition',
					exclusionConditionType: PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.UTILIZATION.name,
					bind: {
						bonusExclusionCondition: '{bonusExclusionsData.carUtilizationExclusionCondition}'
					},
					bindToRecord: 'bonusExclusionsData',
					margin: '0 0 0 12'
				}
			]
		}

	]
})
;