/**
 * Fix for Ext error, where Decorator doesn't check if result is null
 *
 * @author bretislav.kindl
 * @since 09.08.2022
 */
Ext.define('PSAFS.overrides.Decorator', {
	override: 'Ext.Decorator',

	applyComponent: function(config) {
		var result = Ext.factory(config);

		if (result) {
			result.ownerCmp = this;
		}
		return result;
	},
});