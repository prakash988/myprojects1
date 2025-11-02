/**
 * Overrides CheckBoxGroup to remove x-item-invalid class functionality on validitychange
 *
 * @author bretislav.kindl
 * @since 11.01.2023
 */
Ext.define('PSAFS.overrides.CheckBoxGroup', {
	override: 'BC.component.form.CheckBoxGroup',

	initComponent: function () {
		this.callParent(arguments);
		this.removeListener('validitychange', this.validityChangeListenerFunction);
	},

});