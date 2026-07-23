package net.minecraft.world;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.*;

import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.entity.passive.EntityWaterMob;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.util.MathHelper;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.BiomeGenBase.SpawnListEntry;
import net.minecraft.world.chunk.Chunk;

	public class OldSpawnerAnimals
	{
	    private int maxSpawns;
	    private Class spawnBaseClass;
	    private List spawnSubclasses;
	    private Set nearbyChunkSet;
	    private Map classToStringMapping;

	    public OldSpawnerAnimals(int i, EnumCreatureType type)
	    {
	        nearbyChunkSet = new HashSet();
	        maxSpawns = i;
	        spawnBaseClass = type.getCreatureClass();
	        spawnSubclasses = BiomeGenBase.plains.getSpawnableList(type);
	        classToStringMapping = (Map)(this.getField(EntityList.class, null, 1));
	    }

	    public void func_1150_a(World world)
	    {
	        int i = world.countEntities(spawnBaseClass);
	        if(i < maxSpawns)
	        {
	            for(int j = 0; j < 3; j++)
	            {
	                if (spawnBaseClass.isAssignableFrom(EntityWaterMob.class)){
	                    func_1149_a_water(world, 1, null);
	                }else{
	                    func_1149_a(world, 1, null);
	                }
	            }

	        }
	    }
	    
	    public static Object getField(Class c, Object o, String str){
	        Field[] fields = c.getDeclaredFields();
	        for (int i = 0; i < fields.length; i++){
	            if (fields[i].getName().equals(str)){
	                System.out.println("FIXME: Use \""+i+"\" instead of \""+str+"\"!");
	                return getField(c, o, i);
	            }
	        }
	        System.out.println("FIXME: No such field: \""+str+"\"!");
	        return null;
	    }

	    public static Object getField(Class c, Object o, int num){
	        try{
	            Field f = c.getDeclaredFields()[num];
	            f.setAccessible(true);
	            return f.get(o);
	        }catch(Exception ex){
	            System.out.println(ex);
	            return null;
	        }
	    }

	    private boolean isBounds(int x, int z){
	        return false;
	    }

	    protected ChunkPosition func_1151_a(World world, int i, int j)
	    {
	        int k = i + world.rand.nextInt(16);
	        int l = world.rand.nextInt(getWorldHeight(world, i, j));
	        int i1 = j + world.rand.nextInt(16);
	        return new ChunkPosition(k, l, i1);
	    }

	    private int func_1149_a(World world, int i, IProgressUpdate iprogressupdate)
	    {
	        nearbyChunkSet.clear();
	        for(int j = 0; j < world.playerEntities.size(); j++)
	        {
	            EntityPlayer entityplayer = (EntityPlayer)world.playerEntities.get(j);
	            int l = MathHelper.floor_double(entityplayer.posX / 16D);
	            int i1 = MathHelper.floor_double(entityplayer.posZ / 16D);
	            byte byte0 = 4;
	            for(int k1 = -byte0; k1 <= byte0; k1++)
	            {
	                for(int i2 = -byte0; i2 <= byte0; i2++)
	                {
	                    nearbyChunkSet.add(new ChunkCoordIntPair(k1 + l, i2 + i1));
	                }

	            }

	        }

	        int k = 0;
	        Iterator iterator = nearbyChunkSet.iterator();
	        do
	        {
	            if(!iterator.hasNext())
	            {
	                break;
	            }
	            ChunkCoordIntPair chunkcoordintpair = (ChunkCoordIntPair)iterator.next();
	            if(world.rand.nextInt(10) == 0)
	            {
	                List spawnSubclasses2 = cleanSpawnList(world.provider.dimensionId);
	                if (spawnSubclasses2.isEmpty()){
	                    return 0;
	                }
	                int j1 = world.rand.nextInt(spawnSubclasses2.size());
	                ChunkPosition chunkposition = func_1151_a(world, chunkcoordintpair.chunkXPos * 16, chunkcoordintpair.chunkZPos * 16);
	                int l1 = chunkposition.x;
	                int j2 = chunkposition.y;
	                int k2 = chunkposition.z;
	                if(world.getBlock(l1, j2, k2).getMaterial().isOpaque())
	                {
	                    return 0;
	                }
	                if(world.getBlock(l1, j2, k2).getMaterial() != Material.air)
	                {
	                    return 0;
	                }
	                int l2 = 0;
	                while(l2 < 3) 
	                {
	                    int i3 = l1;
	                    int j3 = j2;
	                    int k3 = k2;
	                    byte byte1 = 6;
	                    for(int l3 = 0; l3 < 2; l3++)
	                    {
	                        i3 += world.rand.nextInt(byte1) - world.rand.nextInt(byte1);
	                        j3 += world.rand.nextInt(1) - world.rand.nextInt(1);
	                        k3 += world.rand.nextInt(byte1) - world.rand.nextInt(byte1);
	                        if(!world.getBlock(i3, j3 - 1, k3).getMaterial().isOpaque() || world.getBlock(i3, j3, k3).getMaterial().isOpaque() || world.getBlock(i3, j3, k3).getMaterial().isLiquid() || world.getBlock(i3, j3 + 1, k3).getMaterial().isOpaque())
	                        {
	                            continue;
	                        }
	                        float f = (float)i3 + 0.5F;
	                        float f1 = j3;
	                        float f2 = (float)k3 + 0.5F;
	                        if(world.getClosestPlayer(f, f1, f2, 24D) != null)
	                        {
	                            continue;
	                        }
	                        float f3 = f - (float)world.getWorldInfo().getSpawnX();
	                        float f4 = f1 - (float)world.getWorldInfo().getSpawnY();
	                        float f5 = f2 - (float)world.getWorldInfo().getSpawnZ();
	                        float f6 = f3 * f3 + f4 * f4 + f5 * f5;
	                        if(f6 < 576F)
	                        {
	                            continue;
	                        }
	                        EntityLiving entityliving;
	                        try
	                        {
	                            entityliving = (EntityLiving)((SpawnListEntryBeta)spawnSubclasses2.get(j1)).entityClass.getConstructor(new Class[] {
	                                net.minecraft.world.World.class
	                            }).newInstance(new Object[] {
	                                world
	                            });
	                        }
	                        catch(Exception exception)
	                        {
	                            exception.printStackTrace();
	                            return k;
	                        }
	                        IEntityLivingData entitylivingdata = null;
	                        if ((entityliving instanceof EntityWolf || entityliving instanceof EntityOcelot || entityliving instanceof EntityHorse || entityliving instanceof EntityEnderman) && world.rand.nextInt(10) != 0){
	                            continue;
	                        }
	                        entityliving.setLocationAndAngles(f, f1, f2, world.rand.nextFloat() * 360F, 0.0F);
	                        if(!entityliving.getCanSpawnHere())
	                        {
	                            continue;
	                        }
	                        if(isBounds(i3, k3)){
	                            continue;
	                        }
	                        k++;
	                        world.spawnEntityInWorld(entityliving);
	                        entitylivingdata = entityliving.onSpawnWithEgg(entitylivingdata);
	                    }

	                    l2++;
	                }
	            }
	        } while(true);
	        return k;
	    }

	    private int func_1149_a_water(World world, int i, IProgressUpdate iprogressupdate)
	    {
	        nearbyChunkSet.clear();
	        for(int j = 0; j < world.playerEntities.size(); j++)
	        {
	            EntityPlayer entityplayer = (EntityPlayer)world.playerEntities.get(j);
	            int l = MathHelper.floor_double(entityplayer.posX / 16D);
	            int i1 = MathHelper.floor_double(entityplayer.posZ / 16D);
	            byte byte0 = 4;
	            for(int k1 = -byte0; k1 <= byte0; k1++)
	            {
	                for(int i2 = -byte0; i2 <= byte0; i2++)
	                {
	                    nearbyChunkSet.add(new ChunkCoordIntPair(k1 + l, i2 + i1));
	                }

	            }

	        }

	        int k = 0;
	        Iterator iterator = nearbyChunkSet.iterator();
	        do
	        {
	            if(!iterator.hasNext())
	            {
	                break;
	            }
	            ChunkCoordIntPair chunkcoordintpair = (ChunkCoordIntPair)iterator.next();
	            if(world.rand.nextInt(10) == 0)
	            {
	                List spawnSubclasses2 = cleanSpawnList(world.provider.dimensionId);
	                if (spawnSubclasses2.isEmpty()){
	                    return 0;
	                }
	                int j1 = world.rand.nextInt(spawnSubclasses2.size());
	                ChunkPosition chunkposition = func_1151_a(world, chunkcoordintpair.chunkXPos * 16, chunkcoordintpair.chunkZPos * 16);
	                int l1 = chunkposition.x;
	                int j2 = chunkposition.y;
	                int k2 = chunkposition.z;
	                if(!world.getBlock(l1, j2, k2).getMaterial().isLiquid())
	                {
	                    return 0;
	                }
	                int l2 = 0;
	                while(l2 < 3) 
	                {
	                    int i3 = l1;
	                    int j3 = j2;
	                    int k3 = k2;
	                    byte byte1 = 6;
	                    for(int l3 = 0; l3 < 2; l3++)
	                    {
	                        i3 += world.rand.nextInt(byte1) - world.rand.nextInt(byte1);
	                        j3 += world.rand.nextInt(1) - world.rand.nextInt(1);
	                        k3 += world.rand.nextInt(byte1) - world.rand.nextInt(byte1);
	                        if(!world.getBlock(i3, j3, k3).getMaterial().isLiquid())
	                        {
	                            continue;
	                        }
	                        float f = (float)i3 + 0.5F;
	                        float f1 = j3;
	                        float f2 = (float)k3 + 0.5F;
	                        if(world.getClosestPlayer(f, f1, f2, 24D) != null)
	                        {
	                            continue;
	                        }
	                        float f3 = f - (float)world.getWorldInfo().getSpawnX();
	                        float f4 = f1 - (float)world.getWorldInfo().getSpawnY();
	                        float f5 = f2 - (float)world.getWorldInfo().getSpawnZ();
	                        float f6 = f3 * f3 + f4 * f4 + f5 * f5;
	                        if(f6 < 576F)
	                        {
	                            continue;
	                        }
	                        EntityLiving entityliving;
	                        try
	                        {
	                            entityliving = (EntityLiving)((SpawnListEntryBeta)spawnSubclasses2.get(j1)).entityClass.getConstructor(new Class[] {
	                                net.minecraft.world.World.class
	                            }).newInstance(new Object[] {
	                                world
	                            });
	                        }
	                        catch(Exception exception)
	                        {
	                            exception.printStackTrace();
	                            return k;
	                        }
	                        IEntityLivingData entitylivingdata = null;
	                        entityliving.setLocationAndAngles(f, f1, f2, world.rand.nextFloat() * 360F, 0.0F);
	                        if(!entityliving.getCanSpawnHere())
	                        {
	                            continue;
	                        }
	                        if(isBounds(i3, k3)){
	                            continue;
	                        }
	                        k++;
	                        world.spawnEntityInWorld(entityliving);
	                        entitylivingdata = entityliving.onSpawnWithEgg(entitylivingdata);
	                    }

	                    l2++;
	                }
	            }
	        } while(true);
	        return k;
	    }

	    public static int getWorldHeight(World w, int i, int j){
	        Chunk c = w.getChunkFromBlockCoords(i, j);
	        return Math.max(c.getTopFilledSegment() - 16, 128);
	    }

	    private List cleanSpawnList(int dimensionId){
	        List list = new ArrayList();
	        for (Object o : spawnSubclasses){
	            SpawnListEntry s = (SpawnListEntry)o;
	            String str = (String)(classToStringMapping.get(s.entityClass));
	                list.add(s);
	        }
	        return list;
	    }
	}

