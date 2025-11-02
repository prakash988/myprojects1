/**
 * Administration console action container
 *
 * @author priyanka.khatawate
 * @since 05.06.2019
 */
Ext.define('SDSC.view.admin.AdministrationConsoleActionContainer', {
	extend: 'Ext.field.Container',
	alias: 'widget.sdscAdministrationConsoleActionContainer',

	requires: [
		'Ext.field.Checkbox',
		'Ext.layout.VBox'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'SDSC.modelGen.admin.AdministrationConsoleActionItemOTOModel'
	],

	config: {
		administrationConsoleActionList: undefined
	},

	/**
	 * @param {Array} administrationConsoleActionObject
	 * @returns {Array}
	 */
	applyAdministrationConsoleActionList: function (administrationConsoleActionObject) {
		if (administrationConsoleActionObject) {
			BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

				var enabledPlName = BC.EnumMetadata.permissionLevel.constants.ENABLED.name,
					/** @type SDSC.admin.AdministrationConsoleActionItemOTO */
					actionItem,
					codeOrd,
					actionModeBehavior;


				this.removeAll(true);
				this.add({
					xtype: 'container',
					bind: {
						html: '{serverInfo}'
					}
				});

				for (codeOrd in administrationConsoleActionObject) {
					if (administrationConsoleActionObject.hasOwnProperty(codeOrd)) {
						actionItem = administrationConsoleActionObject[codeOrd];
						actionModeBehavior = actionItem.administrationConsoleActionPerformPermissionLevel === enabledPlName
							? BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
							: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll;

						this.add({
							xtype: 'checkboxfield',
							modeBehavior: actionModeBehavior,
							boxLabel: actionItem.administrationConsoleAction.text,
							bind: {
								permissionLevel: actionItem.administrationConsoleActionPerformPermissionLevel
							},
							checked: actionItem.selected,
							bodyAlign: 'start',
							codeOrd: codeOrd,
							name: 'actionList' + '.' + codeOrd + '.' + SDSC.modelGen.admin.AdministrationConsoleActionItemOTOModel.metadata.selected.name,
							listeners: {
								change: function (e) {
									e.lookupViewModel().set('administrationConsoleRecord.actionList.' + e.codeOrd + '.selected', true)
								}
							}
						});
					}
				}
			}, this);
		}
		return administrationConsoleActionObject;
	},
	layout: {
		type: 'vbox'
	}
});