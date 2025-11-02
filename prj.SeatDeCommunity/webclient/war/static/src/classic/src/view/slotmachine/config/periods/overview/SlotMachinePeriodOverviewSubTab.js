/**
 * Slot Machine Period Overview Sub Tab
 *
 * @author Divya Sharma
 * @since 02-11-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.overview.SlotMachinePeriodOverviewSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdscSlotMachinePeriodOverviewSubTab',

	requires: [
		'BC.component.Button',
		'BC.component.form.CheckBox',
		'BC.component.form.DateField',
		'BC.component.form.FormPanel',
		'BC.component.form.TextField',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.Table',
		'Ext.layout.container.VBox',
		'SDSC.component.slotmachine.config.SlotMachineConfigImage',
		'SDSC.i18n',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachineOverviewDefinitionDataOTOModel',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachineOverviewPuzzleDefinitionOTOModel',
		'SDSC.view.slotmachine.config.periods.overview.SlotMachinePeriodOverviewSubTabController',
		'SDSC.view.slotmachine.config.periods.overview.SlotMachinePeriodOverviewSubTabViewModel'
	],

	controller: 'sdscSlotMachinePeriodOverviewSubTabController',
	viewModel: { type: 'sdscSlotMachinePeriodOverviewSubTabViewModel' },

	title: SDSC.i18n.text.KEY160,
	listeners: {
		activate: 'onRefresh'
	},
	scrollable: true,
	modeHolder: true,
	bind: {
		mode: '{periodOverviewMode}'
	},

	tbar: [
		BC.component.Button.createButtonEdit({
			handler: 'onEdit',
			margin: '5 5 5 10',
			bind: {
				modeBehavior: '{periodOverviewModificationModeBehavior}'
			}
		}),
		BC.component.Button.createButtonSave({
			handler: 'onSave',
			margin: '5 5 5 10',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
		}),
		BC.component.Button.createButtonCancel({
			handler: 'onCancel',
			margin: '5 5 5 10',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
		})
	],
	layout: {
		type: 'vbox'
	},

	items: [
		{
			xtype: 'bcFormPanel',
			markEditableFields: true,
			padding: '5 5 0 5',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			defaults: {
				margin: '5 10'
			},
			items: [
				{
					xtype: 'container',
					padding: '5 5 0 5',
					layout: {
						type: 'hbox'
					},
					defaults: {
						margin: '5 10'
					},
					items: [
						{
							xtype: 'bcTextField',
							fieldLabel: SDSC.i18n.text.KEY126,
							width: 500,
							metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachineOverviewDefinitionDataOTOModel.metadata.title,
							bind: {
								value: '{overviewDefinitionData.title}'
							},
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
						},
						{
							xtype: 'box',
							flex: 1
						},
						{
							xtype: 'sdscSlotMachineConfigImage',
							fieldLabel: SDSC.i18n.text.KEY204,
							metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachineOverviewDefinitionDataOTOModel.metadata.backgroundImage,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
							bind: {
								value: '{overviewDefinitionData.backgroundImage}'
							},
							downloadAllowed: true,
							width: 466,
							labelWidth: 120,
							allowBlank: false,
							fileField: {
								allowBlank: false
							}
						}
					]
				},
				{
					xtype: 'bcCheckBox',
					boxLabel: SDSC.i18n.text.KEY209,
					labelWidth: 150,
					width: 200,
					margin: '5 5 5 30',
					metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachineOverviewDefinitionDataOTOModel.metadata.puzzleActive,
					listeners: {
						change: 'onPuzzleActiveChange'
					},
					bind: {
						modeBehavior: '{puzzleActiveModificationModeBehavior}',
						value: '{overviewDefinitionData.puzzleActive}'
					}
				},
				{
					xtype: 'container',
					padding: '5 5 0 5',
					layout: {
						type: 'table',
						columns: 3,
						tdAttrs: {
							vAlign: 'top'
						}
					},
					hidden: true,
					bind: {
						hidden: '{isSectionHidden}'
					},
					items:
						(function () {
							var r = [];
							for (var index = 1; index <= 6; index++) {
								r.push({
									title: SDSC.i18n.text.KEY217 + ' ' + index,
									xtype: 'fieldset',
									cls: 'sdsc-overview-fieldset-background',
									width: 400,
									checkboxToggle: true,
									collapsed: true,
									config: {
										count: index
									},
									checkbox: {
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
										bind: {
											value: '{overviewDefinitionData.puzzleDefinition' + index + 'Flag}'
										}
									},
									listeners: {
										collapse: 'onPuzzleDefinitionCollapse',
										expand: 'onPuzzleDefinitionExpand'
									},
									margin: '5 0 0 10',
									padding: '5 10 0 10',
									items: [
										{
											items: (function () {

												var fOverviewPuzzleDefinitionOTO = SDSC.modelGen.lottery.slotmachine.config.SlotMachineOverviewPuzzleDefinitionOTOModel.metadata;

												return [
													{
														xtype: 'bcTextField',
														fieldLabel: SDSC.i18n.text.KEY126,
														width: 360,
														modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
														metadata: fOverviewPuzzleDefinitionOTO.title,
														bind: {
															value: '{overviewDefinitionData.puzzleDefinition' + index + '.' + fOverviewPuzzleDefinitionOTO.title.name + '}'
														}
													},
													{
														xtype: 'sdscSlotMachineConfigImage',
														fieldLabel: SDSC.i18n.text.KEY204,
														flex: 1,
														metadata: fOverviewPuzzleDefinitionOTO.defaultImage,
														modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
														bind: {
															value: '{overviewDefinitionData.puzzleDefinition' + index + '.' + fOverviewPuzzleDefinitionOTO.defaultImage.name + '}'
														},
														downloadAllowed: true,
														width: 360
													},
													{
														xtype: 'sdscSlotMachineConfigImage',
														fieldLabel: SDSC.i18n.text.KEY179,
														metadata: fOverviewPuzzleDefinitionOTO.activeImage,
														modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
														flex: 1,
														bind: {
															value: '{overviewDefinitionData.puzzleDefinition' + index + '.' + fOverviewPuzzleDefinitionOTO.activeImage.name + '}'
														},
														downloadAllowed: true,
														width: 360,
														fileField: {
															allowBlank: false,
															validate: function(){
																return !this.isVisible(true) || this.isValid();
															}
														}
													},
													{
														xtype: 'bcDateField',
														fieldLabel: SDSC.i18n.text.KEY194,
														bind: {
															value: '{overviewDefinitionData.puzzleDefinition' + index + '.' + fOverviewPuzzleDefinitionOTO.activeSince.name + '}'
														},
														width: 360,
														metadata: fOverviewPuzzleDefinitionOTO.activeSince,
														modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
														editable: false
													}
												]
											})()
										}
									]
								})
							}
							return r;
						})()
				}
			]
		}
	]
});
