/**
 * Administration console action container
 *
 * @author simon.kohout
 * @since 23.05.2017
 */
Ext.define('SDSC.component.admin.AdministrationConsoleActionContainer', {
	extend: 'Ext.form.FieldContainer',
	alias: 'widget.sdscAdministrationConsoleActionContainer',

	requires: [
		'Ext.layout.container.Table'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'Ext.form.field.Checkbox',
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
					actionModeBehaviour;

				this.removeAll(true);

				for (codeOrd in administrationConsoleActionObject) {
					if (administrationConsoleActionObject.hasOwnProperty(codeOrd)) {
						actionItem = administrationConsoleActionObject[codeOrd];

						actionModeBehaviour = actionItem.administrationConsoleActionPerformPermissionLevel === enabledPlName
							? BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
							: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll;

						this.add({
							xtype: 'checkboxfield',
							modeBehavior: actionModeBehaviour,
							width: 200,
							boxLabel: actionItem.administrationConsoleAction.text,
							name: 'actionList' + '.' + codeOrd + '.' + SDSC.modelGen.admin.AdministrationConsoleActionItemOTOModel.metadata.selected.name
						});
					}

				}


			}, this);
		}
		return administrationConsoleActionObject;

	},

	layout: {
		type: 'table',
		columns: 1
	}
});