/**
 * MainSubMenuButton
 *
 * @author adam.dressler
 * @since 24.11.2017
 */

Ext.define('PSAFS.view.common.component.MainSubMenuButton', {
	extend: 'Ext.button.Button',
	alias: 'widget.psafsMainSubMenuButton',

	requires: [
		'PSAFS.utils.MandantUtils'
	],

	cls: 'main-submenu-item',
	textAlign: 'left',
	ui: PSAFS.utils.MandantUtils.getMandantUI('psafsTopControlToolbarBtn-', BC.userContext),

	style: 'padding-top: 4px; padding-bottom: 4px; margin-left: 0px; padding-left: 0px;',

	listeners: {
		render: function () {
			if (!this.getMenu()) {
				this.onAfter('click', function () {
					this.up().hide();
					if (this.up().up().up().xtype === 'psafsMainSubmenu'){
						this.up().up().up().hide();
					}
				});
			}
		}
	}
});