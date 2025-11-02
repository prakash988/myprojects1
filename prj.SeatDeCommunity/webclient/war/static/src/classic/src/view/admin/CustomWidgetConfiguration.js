/**
 * Custom Widget Configuration View
 *
 * @author Divya Sharma
 * @since 16-08-2017
 */
Ext.define('SDSC.view.admin.CustomWidgetConfiguration', {
	extend: 'Ext.Container',
	alias: 'widget.sdscCustomWidgetConfiguration',

	requires: [
		'BC.component.Button',
		'BC.component.form.CheckBox',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.TextArea',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.form.field.FileButton',
		'Ext.layout.container.Fit',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.panel.Panel',
		'SDSC.component.admin.ImageBox',
		'SDSC.i18n',
		'SDSC.modelGen.admin.competition.CustomWidgetConfigurationOTOModel',
		'SDSC.view.admin.CustomWidgetConfigurationController',
		'SDSC.view.admin.CustomWidgetConfigurationViewModel'
	],

	viewModel: {
		type: 'sdscCustomWidgetConfigurationViewModel'
	},
	controller: 'sdscCustomWidgetConfigurationController',

	layout: {
		type: 'hbox',
		align: 'stretch'
	},
	modeHolder: true,
	bind: {
		mode: '{widgetMode}'
	},
	style: { backgroundColor: '#f6f6f6' },
	padding: 10,
	items: [
		{
			xtype: 'fieldset',
			title: SDSC.i18n.text.KEY80,
			margin: '0 10 10 0',
			autoScroll: true,
			listeners: {
				render: 'onRefresh'
			},
			items: [
				{
					xtype: 'panel',
					bodyStyle: { backgroundColor: '#d2d2d2' },
					bind: {
						title: '{title}'
					},
					listeners: {
						render: 'onTitleChange'
					},
					cls: 'widget-panel',
					margin: '5 5 0 5',
					width: 285,
					items: [
						{
							xtype: 'sdscImageBox',
							margin: '12 5 15 12',
							setEditHidden: function (val) {
								this.setMargin(val ? 0 : '0 0 0 35');
							},
							bind: {
								imageFile: '{imageFile}',
								imageHeight: '{imgHeight}',
								imageId: '{widgetData.' + SDSC.modelGen.admin.competition.CustomWidgetConfigurationOTOModel.metadata.imageId.name + '}'
							}
						},
						{
							xtype: 'box',
							margin: '15 10 10 12',
							bind: {
								html: '{ widgetData.' + SDSC.modelGen.admin.competition.CustomWidgetConfigurationOTOModel.metadata.text.name + '}'
							}
						}
					]
				}
			]
		},
		{
			xtype: 'fieldset',
			title: SDSC.i18n.text.KEY90,
			flex: 1,
			layout: 'fit',
			items: [
				{
					xtype: 'bcFormPanel',
					bindToRecord: 'widgetData',
					bodyPadding: 0,
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					items: [
						{
							xtype: 'bcCheckBox',
							fieldLabel: SDSC.i18n.text.KEY103,
							metadata: SDSC.modelGen.admin.competition.CustomWidgetConfigurationOTOModel.metadata.active,
							bind: {
								disabled: '{!fieldDisabled}'
							}
						},
						{
							xtype: 'bcLocalizedEnumCombo',
							editable: false,
							forceSelection: true,
							metadata: SDSC.modelGen.admin.competition.CustomWidgetConfigurationOTOModel.metadata.position,
							enumName: SDSC.EnumMetadata.admin.CustomWidgetPosition.systemName,
							margin: '5 0',
							maxWidth: 300,
							fieldLabel: SDSC.i18n.text.KEY81,
							disabled: true,
							listeners: {
								change: 'onPositionChange'
							},
							bind: {
								disabled: '{!fieldDisabled}'
							}
						},
						{
							xtype: 'bcTextField',
							margin: '5 0',
							fieldLabel: SDSC.i18n.text.KEY83,
							metadata: SDSC.modelGen.admin.competition.CustomWidgetConfigurationOTOModel.metadata.title,
							disabled: true,
							listeners: {
								change: 'onTitleChange'
							},
							bind: {
								disabled: '{!fieldDisabled}'
							}
						},
						{
							xtype: 'container',
							layout: 'vbox',
							margin: '5 5 5 5',
							items: [
								{
									xtype: 'filebutton',
									margin: '5 0 0 100',
									text: SDSC.i18n.text.KEY91,
									publishes: 'file',
									setFile: function (file) {
										if (!file) {
											this.reset();
										}
									},
									listeners: {
										change: 'onChange'
									},
									disabled: false,
									bind: {
										file: '{imageFile}',
										hidden: '{!fieldDisabled}'
									}
								}
							]
						},
						{
							xtype: 'bcCheckBox',
							margin: '5 0',
							fieldLabel: SDSC.i18n.text.KEY86,
							boxLabel: '&nbsp;&nbsp;&nbsp;' + SDSC.i18n.text.KEY104,
							metadata: SDSC.modelGen.admin.competition.CustomWidgetConfigurationOTOModel.metadata.linkEnabled,
							listeners: {
								change: 'onLinkEnableChange'
							},
							bind: {
								disabled: '{!fieldDisabled}'
							}
						},
						{
							xtype: 'bcLocalizedEnumCombo',
							editable: false,
							forceSelection: true,
							metadata: SDSC.modelGen.admin.competition.CustomWidgetConfigurationOTOModel.metadata.linkType,
							enumName: SDSC.EnumMetadata.admin.CustomWidgetLinkType.systemName,
							margin: '5 0',
							maxWidth: 300,
							fieldLabel: SDSC.i18n.text.KEY94,
							disabled: true,
							listeners: {
								select: 'onLinkTypeSelect'
							},
							bind: {
								disabled: '{linkFieldDisabled}',
								hidden: '{linkFieldHidden}'
							}
						},
						{
							xtype: 'bcTextField',
							margin: '5 0',
							fieldLabel: SDSC.i18n.text.KEY82,
							metadata: SDSC.modelGen.admin.competition.CustomWidgetConfigurationOTOModel.metadata.linkUrl,
							disabled: true,
							hidden: true,
							allowBlank: false,
							bind: {
								disabled: '{linkFieldDisabled || !competitionComboHidden}',
								hidden: '{!competitionComboHidden || linkFieldHidden}'
							}
						}, {
							xtype: 'bcKeyValueCombo',
							editable: false,
							forceSelection: true,
							metadata: SDSC.modelGen.admin.competition.CustomWidgetConfigurationOTOModel.metadata.competition,
							fieldLabel: SDSC.i18n.text.KEY105,
							margin: '5 0',
							maxWidth: 300,
							disabled: true,
							hidden: true,
							allowBlank: false,
							bind: {
								store: '{competitionStore}',
								hidden: '{competitionComboHidden || linkFieldHidden}',
								disabled: '{linkFieldDisabled || competitionComboHidden}'
							}
						},
						{
							xtype: 'bcTextArea',
							margin: '5 0',
							editing: true,
							width: 300,
							height: 260,
							metadata: SDSC.modelGen.admin.competition.CustomWidgetConfigurationOTOModel.metadata.text,
							disabled: true,
							bind: {
								disabled: '{!fieldDisabled}'
							}
						},
						{
							xtype: 'container',
							layout: { type: 'hbox' },
							items: [
								BC.component.Button.createButtonSave({
									handler: 'onSave',
									formBind: true,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
								}),
								BC.component.Button.createButtonCancel({
									handler: 'onCancel',
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
								}),
								BC.component.Button.createButtonEdit({
									handler: 'onEdit',
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly

								})
							]
						}
					]
				}
			]
		}
	]
});
