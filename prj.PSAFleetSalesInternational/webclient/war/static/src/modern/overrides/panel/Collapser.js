/**
 * Changes the orientation of the expand/collapse icon
 * - from -> expand: 'down'  and collapse: 'up'
 * - to   -> expand: 'right' and collapse: 'down'
 *
 * @author petr.darbujan
 * @since 08.11.2022
 */
Ext.define('PSAFS.overrides.panel.Collapser', {
	override: 'Ext.panel.Collapser',

	privates: {
		collapsingDirections: {
			//top: ['down', 'right'],  //PDA: ext's definition
			top: ['down', 'right'],    //PDA: our definition
			left: ['left', 'right'],
			bottom: ['down', 'up'],
			right: ['right', 'left']
		}

	}

});