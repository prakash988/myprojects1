/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 15.08.2018
 */
Ext.define('PSAFS.overrides.CartesianChart', {
	override: 'Ext.chart.CartesianChart',

	initComponent: function () {
		var mandantFontFamily = this.getMandantFontFamily();

		if (mandantFontFamily) {
			this.axes.forEach(function (axis) {
				axis.setLabel(
					{ fontFamily: mandantFontFamily }
				);
			});
		}
	},

	getMandantFontFamily: function () {
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;
		mandantContext = mandantContext || BC.userContext;

		if (!mandantContext){
			return
		}

		return mandantContext === 'P' ? 'peugeotNormal': 'ubuntu';
	}
});