package net.minecraft.tileentity;

import net.minecraft.init.Blocks;

public class TileEntitySprinkler extends TileEntity {
	
	public int angle = 0;
	public int power = 0;
	
	private double pointX = coordX + 1.0;
	private double pointZ = coordZ + 1.0;
	private double axisX = coordX + 0.5;
	private double axisZ = coordZ + 0.5;
	
	private double rotatedX;
	private double rotatedZ;
	
    public void updateEntity() 
    {
    	if(this.hasWorldObj())
    	{
    		if(this.getWorldObj().getBlock(coordX, coordY-1, coordZ) == Blocks.gearbox)
    		{
    			if((this.worldObj.getBlockMetadata(coordX, coordY-1, coordZ) % 2) == 1)
    			{
    				power = 10;
    			}
    		}
    	}
    	
    	power--;
    	
    	if(power > 0)
    	{
    		angle+=4;
    	}
    	
    	if(angle >= 360)
    	{
    		angle = 0;
    	}
    	
    	if(power > 0){
	    	rotatedX = coordX + Math.cos(Math.toRadians(angle)) * (pointX - axisX) + Math.sin(Math.toRadians(angle)) * (pointZ - axisZ) + axisX;
	    	rotatedZ = coordZ + Math.cos(Math.toRadians(angle)) * (pointZ - axisZ) - Math.sin(Math.toRadians(angle)) * (pointX - axisX) + axisZ;
	
	    	//this.worldObj.spawnParticle("splash", coordX+ 0.5, coordY + 1, coordZ + 0.5, 5, 5, 0);
	    	this.worldObj.spawnParticle("splash", rotatedX, coordY + 1.25 , rotatedZ, 0, 0, 0);
	    	
	    	rotatedX = coordX + Math.cos(Math.toRadians(angle) + Math.toRadians(180)) * (pointX + 0.5F - axisX) + Math.sin(Math.toRadians(angle) + Math.toRadians(180)) * (pointZ + 0.5F - axisZ) + axisX;
	    	rotatedZ = coordZ + Math.cos(Math.toRadians(angle) + Math.toRadians(180)) * (pointZ + 0.5F - axisZ) - Math.sin(Math.toRadians(angle) + Math.toRadians(180)) * (pointX + 0.5F - axisX) + axisZ;
	    	
	    	this.worldObj.spawnParticle("splash", rotatedX, coordY + 1.25, rotatedZ, 0, 0, 0);
	    	
	    	rotatedX = coordX + Math.cos(Math.toRadians(angle) + Math.toRadians(180)) * (pointX - axisX) + Math.sin(Math.toRadians(angle) + Math.toRadians(180)) * (pointZ - axisZ) + axisX;
	    	rotatedZ = coordZ + Math.cos(Math.toRadians(angle) + Math.toRadians(180)) * (pointZ - axisZ) - Math.sin(Math.toRadians(angle) + Math.toRadians(180)) * (pointX - axisX) + axisZ;
	    	
	    	this.worldObj.spawnParticle("splash", rotatedX, coordY + 1.25, rotatedZ, 0, 0, 0);
	    	//this.worldObj.spawnParticle("splash", coordX+ 2, coordY + 1.5, coordZ + 0.5, 5, 5, 0);
    	}
    }

}
