/**
 * Field for displaying status checkbox in edit and enum in view
 *
 * @author bretislav.kindl
 * @since 06.10.2020
 */
Ext.define('PSAFS.component.form.StatusField', {
    extend: 'Ext.Container',
	alias: 'widget.psafsStatusField',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.LocalizedEnumCombo',
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel'
	],

	items: [
		{
			xtype: 'bcCheckBox',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
			fieldLabel: PSAFS.i18n.text.STATUS,
			metadata: PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel.metadata.active,
		},
		{
			xtype: 'bcLocalizedEnumCombo',
			fieldLabel: PSAFS.i18n.text.STATUS,
			editable: false,
			hideTrigger: true,
			allowBlank: false,
			queryParam: 'query',
			enumName: PSAFS.EnumMetadata.common.DataLifecycleState.systemName,
			metadata: PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel.metadata.state,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledHiddenHidden
		}
    ]
});